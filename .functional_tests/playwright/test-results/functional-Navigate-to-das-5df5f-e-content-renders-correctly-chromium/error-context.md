# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> Navigate to /dashboard and verify page content renders correctly
- Location: functional.spec.ts:5:5

# Error details

```
Error: page.goto: net::ERR_CONNECTION_REFUSED at http://localhost:63543/dashboard
Call log:
  - navigating to "http://localhost:63543/dashboard", waiting until "load"

```

# Test source

```ts
  1  | import { test, expect } from '@playwright/test';
  2  | 
  3  | const baseUrl = process.env.BASE_URL || 'http://localhost:63543';
  4  | 
  5  | test('Navigate to /dashboard and verify page content renders correctly', async ({ page }) => {
> 6  |   const response = await page.goto(`${baseUrl}/dashboard`);  
     |                               ^ Error: page.goto: net::ERR_CONNECTION_REFUSED at http://localhost:63543/dashboard
  7  |   expect(response).not.toBeNull();  
  8  |   expect(response!.status()).toBeLessThan(500);  
  9  |   await page.waitForLoadState('networkidle');
  10 | });
  11 | test.describe('LoginFormComponent Page', () => {
  12 |   test.beforeEach(async ({ page }) => {
  13 |     await page.goto(`${baseUrl}/login`);
  14 |     await page.waitForLoadState('networkidle');
  15 |   });
  16 | 
  17 |   test('/login displays heading Please sign in page renders correctly', async ({ page }) => {
  18 | await expect(page.locator('text=Please sign in')).toBeVisible();
  19 |   });
  20 | 
  21 |   test('form submission works correctly', async ({ page }) => {
  22 | await page.locator('#username').fill('User Name');
  23 | await page.locator('#password').fill('TestPassword123!');
  24 | await page.locator('#username button, #username input[type=submit]').click();
  25 | await expect(page.locator('text=500')).toBeHidden();
  26 | await expect(page.locator('text=Exception')).toBeHidden();
  27 |   });
  28 | });
  29 | test('Submit empty form on /login shows validation error', async ({ page }) => {
  30 |   const response = await page.goto(`${baseUrl}/login`);  
  31 |   expect(response).not.toBeNull();  
  32 |   expect(response!.status()).toBeLessThan(500);  
  33 |   await page.waitForLoadState('networkidle');
  34 | await page.locator('#username button:has-text("Submit"), #username input[type=submit], #username button').click();
  35 | await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  36 | await expect(page.locator('text=NullPointerException')).toBeHidden();
  37 | await expect(page.locator('body')).toBeVisible();
  38 | });
  39 | test('Verify servlet at /auth/logout handles POST submission', async ({ page }) => {
  40 |   const response = await page.goto(`${baseUrl}/auth/logout`);  
  41 |   expect(response).not.toBeNull();  
  42 |   expect(response!.status()).toBeLessThan(500);  
  43 |   await page.waitForLoadState('networkidle');
  44 | await expect(page.locator('body')).toBeVisible();
  45 | });
  46 | test('Verify servlet at /auth/login handles POST submission', async ({ page }) => {
  47 |   const response = await page.goto(`${baseUrl}/auth/login`);  
  48 |   expect(response).not.toBeNull();  
  49 |   expect(response!.status()).toBeLessThan(500);  
  50 |   await page.waitForLoadState('networkidle');
  51 | await expect(page.locator('body')).toBeVisible();
  52 | });
  53 | 
```