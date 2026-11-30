# MockAPI setup

1. Go to https://mockapi.io and sign up / log in.
2. Click "New Project" and name it "Beirut Transit".
3. Click "New Resource" and name it `lines`. Keep the fields `name`, `stops`, `times` (the generated types do not matter).
4. Open the data of `lines`, press Ctrl+A in the box, paste the whole content of `mockapi_lines.json`, and click Update. You should see 6 records.
5. Copy the project address (like `https://xxxxxxxx.mockapi.io/`) into `BASE_URL` in `RetrofitClient.kt`. It must end with `/`.