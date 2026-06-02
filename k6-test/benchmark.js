import http from 'k6/http';
import { check, sleep } from 'k6';

const BASE_URL = __ENV.TARGET_URL || 'http://localhost:8080';
const SCENARIO = __ENV.SCENARIO || 'low';

export const options = {
    scenarios: {
        benchmark: {
            executor: 'constant-vus',
            vus: SCENARIO === 'high' ? 500 : 100,
            duration: '30s',
            exec: 'dashboard',
        },
    },
    thresholds: {
        http_req_duration: ['p(95)<5000'],
    },
};

export function dashboard() {
    const res = http.get(`${BASE_URL}/products/dashboard`);
    check(res, {
        'status is 200': (r) => r.status === 200,
    });
    sleep(0.1);
}
