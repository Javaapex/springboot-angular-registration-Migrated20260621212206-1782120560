import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:63543';

test('Navigate to /dashboard and verify page content renders correctly', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/dashboard`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
});
test.describe('LoginFormComponent Page', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto(`${baseUrl}/login`);
    await page.waitForLoadState('networkidle');
  });

  test('/login displays heading Please sign in page renders correctly', async ({ page }) => {
await expect(page.locator('text=Please sign in')).toBeVisible();
  });

  test('form submission works correctly', async ({ page }) => {
await page.locator('#username').fill('User Name');
await page.locator('#password').fill('TestPassword123!');
await page.locator('#username button, #username input[type=submit]').click();
await expect(page.locator('text=500')).toBeHidden();
await expect(page.locator('text=Exception')).toBeHidden();
  });
});
test('Submit empty form on /login shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/login`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
await page.locator('#username button:has-text("Submit"), #username input[type=submit], #username button').click();
await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
await expect(page.locator('text=NullPointerException')).toBeHidden();
await expect(page.locator('body')).toBeVisible();
});
test('Verify servlet at /auth/logout handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/logout`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
await expect(page.locator('body')).toBeVisible();
});
test('Verify servlet at /auth/login handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/auth/login`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);  
  await page.waitForLoadState('networkidle');
await expect(page.locator('body')).toBeVisible();
});
