const https = require('https');
const http = require('http');
const fs = require('fs');
const path = require('path');
const httpProxy = require('http-proxy');

const HTTP_PORT = 80;
const HTTPS_PORT = 443;
const DIST_DIR = path.join(__dirname, 'dist');

// 读取证书
const options = {
  key: fs.readFileSync(path.join(__dirname, '../certs/key.pem')),
  cert: fs.readFileSync(path.join(__dirname, '../certs/cert.pem'))
};

// 创建代理服务器
const proxy = httpProxy.createProxyServer({
  target: 'http://localhost:8080',
  changeOrigin: true
});

const MIME_TYPES = {
  '.html': 'text/html',
  '.js': 'text/javascript',
  '.css': 'text/css',
  '.json': 'application/json',
  '.png': 'image/png',
  '.jpg': 'image/jpg',
  '.gif': 'image/gif',
  '.svg': 'image/svg+xml',
  '.ico': 'image/x-icon'
};

// 请求处理函数
const handleRequest = (req, res) => {
  // 如果是 API 请求，代理到后端
  if (req.url.startsWith('/api')) {
    proxy.web(req, res, (err) => {
      console.error('Proxy error:', err);
      res.writeHead(503, { 'Content-Type': 'text/plain' });
      res.end('Backend service unavailable');
    });
    return;
  }

  // 处理静态文件
  let filePath = path.join(DIST_DIR, req.url === '/' ? 'index.html' : req.url);

  const extname = String(path.extname(filePath)).toLowerCase();
  const contentType = MIME_TYPES[extname] || 'application/octet-stream';

  fs.readFile(filePath, (error, content) => {
    if (error) {
      if (error.code === 'ENOENT') {
        // 如果文件不存在，返回 index.html (SPA 路由支持)
        fs.readFile(path.join(DIST_DIR, 'index.html'), (err, indexContent) => {
          if (err) {
            res.writeHead(500);
            res.end('Server Error');
          } else {
            res.writeHead(200, { 'Content-Type': 'text/html' });
            res.end(indexContent, 'utf-8');
          }
        });
      } else {
        res.writeHead(500);
        res.end('Server Error: ' + error.code);
      }
    } else {
      res.writeHead(200, { 'Content-Type': contentType });
      res.end(content, 'utf-8');
    }
  });
};

// 创建 HTTP 服务器（重定向到 HTTPS）
const httpServer = http.createServer((req, res) => {
  res.writeHead(301, { 'Location': 'https://' + req.headers.host + req.url });
  res.end();
});

// 创建 HTTPS 服务器
const httpsServer = https.createServer(options, handleRequest);

// 启动服务器
httpServer.listen(HTTP_PORT, '0.0.0.0', () => {
  console.log(`HTTP server running on http://0.0.0.0:${HTTP_PORT} (redirecting to HTTPS)`);
});

httpsServer.listen(HTTPS_PORT, '0.0.0.0', () => {
  console.log(`HTTPS server running on https://0.0.0.0:${HTTPS_PORT}`);
  console.log(`API requests proxied to http://localhost:8080`);
});
