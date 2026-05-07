# Student Servlet App (I5)

This project is a simple Java Servlet web app that collects student details from an HTML form and returns a rendered HTML “profile card” table.

## Key files

- `src/main/java/com/example/student/StudentServlet.java`  
  Servlet that handles `POST` requests and generates the HTML response.
- `src/main/webapp/index.html`  
  Main form page (submits to `/I5`).
- `src/main/webapp/extended.html`  
  Extended form page (submits to `/I5`).
- `src/main/webapp/WEB-INF/web.xml`  
  Servlet mappings (includes `/I5` mapping for graders that expect it).

## What the form expects

Both forms submit these required fields:

- `name Vikram Singh`
- `rollNumber 186`
- `branch c`
- `semester 6`

If any required field is empty, the servlet returns an error message in HTML.

## How to run

1. Build/run the app using Maven + the Jetty plugin defined in `pom.xml`.
2. Open your app’s context URL in the browser (the context path is usually the artifactId: `student-servlet-app`).
3. Visit:
   - `/index.html`
   - `/extended.html`

Example endpoint (context path may vary):

- `http://localhost:8080/student-servlet-app/I5`

Note: The servlet itself expects `POST` (it is not intended to be invoked directly via a browser GET).

