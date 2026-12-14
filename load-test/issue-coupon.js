import http from 'k6/http';
import { Counter } from 'k6/metrics';

const success = new Counter('issue_success');
const fail = new Counter('issue_fail');

export const options = {
  scenarios: {
    burst: {
      executor: 'shared-iterations',
      vus: 100,
      iterations: 1000,
      maxDuration: '1m',
    },
  },
};

const servers = ['http://localhost:8080', 'http://localhost:8081'];
const couponId = 2;

export default function () {
  const server = servers[(__VU + __ITER) % 2];
  const res = http.post(`${server}/coupons/${couponId}/issue`);
  if (res.status === 200) {
    success.add(1);
  } else {
    fail.add(1);
  }
}