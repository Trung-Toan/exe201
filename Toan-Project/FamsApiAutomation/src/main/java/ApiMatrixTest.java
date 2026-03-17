import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class ApiMatrixTest {

    private static final String BASE_URL = "http://localhost:8889";
    private static final String API_EXCEL_PATH = "fams_api_matrix.xlsx";
    private static final String PERM_EXCEL_PATH = "role_permissions.xlsx";
    private static final String EXCEL_OUT_PATH = "fams_api_matrix_final_evaluated.xlsx";

    private static final Map<String, String> ROLE_TOKENS = new LinkedHashMap<>();
    static {
        // Điền lại Tokens của bạn ở đây
        ROLE_TOKENS.put("ACADEMY_MANAGER", "eyJraWQiOiI3ODRjODA5MS0wMzE3LTQ0NjQtYWQwNS05MTg3ZDhjMGIxNTEiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJhY2FkZW15X21hbmFnZXIiLCJleHAiOjE3NzI2OTU5OTEsImlhdCI6MTc3MjUyMzE5MSwiYXV0aG9yaXRpZXMiOiJST0xFX0FDQURFTVlfTUFOQUdFUiJ9.eIuLyLSf6CERspeY9FsJ3VSROjwjIpv16Ws2pw4Eis7YU3bzwJ6IlTucAlNS3NjZTlFzlNtjyzAG6aZlJgpGYkUNXOmYIOPPJl7NRhlh1zSny98oqu662RLDemEmUIJ5DYejb2CxBkynyjrKLzQcwSFoK6GzlkNGgF9IqO8EMME6o0TdHb1u09N5FNJzVaZcW9BNavHYJ1yrU_5mNwmbzzpA0QN49VMmMgWO-EmWAhO4I9vFKuwfikC9ApI8NlRG-0hW0lvfZKSHxYgARIXvbtw-WipktoF7wJo8uaEAQZ1AmgyRqxS9Ml6LCvxG1An79N-aqqkeccjA9jTAdyHBPg");
        ROLE_TOKENS.put("DELIVERY_MANAGER", "eyJraWQiOiI3ODRjODA5MS0wMzE3LTQ0NjQtYWQwNS05MTg3ZDhjMGIxNTEiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJkZWxpdmVyeV9tYW5hZ2VyIiwiZXhwIjoxNzcyNzczOTM0LCJpYXQiOjE3NzI2MDExMzQsImF1dGhvcml0aWVzIjoiUk9MRV9ERUxJVkVSWV9NQU5BR0VSIn0.fZ6q787ibAZX6pGvACyEgsgLDOoTe21fceHMDNc8j-Oc258y1gJHgvpQM1_icdTvwnFHQaIdWVR8r271N9wuvnzBbaE1S1NkSTPWXf0zHTI8VyBeV9WRKXx9U5OZslSPvAPSvfEVGL2Nis-Kz9l79kQJkczdbXS31yZAM5Yn3qecu20c9HxNIu35JKb1eZmHWIuGfKwakkfvByx75lphiRq3S2e5ezxtnDtXlE0j674prPnxB0DhJz5YmTVvIMDWeTM56sfriRYu4LO96S2azuXC-KXz4c0wzd0-nbgrI-lcb0AQUOfoWG0LXx3BLBBMtFx6AWbGIWbjfAhFMVsvOQ");
        ROLE_TOKENS.put("INSTRUCTOR", "eyJraWQiOiI3ODRjODA5MS0wMzE3LTQ0NjQtYWQwNS05MTg3ZDhjMGIxNTEiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJpbnN0cnVjdG9yIiwiZXhwIjoxNzcyNzczOTY5LCJpYXQiOjE3NzI2MDExNjksImF1dGhvcml0aWVzIjoiUk9MRV9JTlNUUlVDVE9SIn0.FoEBm8l2PTBddGbsW4YxmR8qkh_3NBG2UQi23cwVD0AHMjvyRNIx7SHEimrUrU9NwosQuCZy-liVgqeYyzWw0pOBCMZp7G3My0Bcz9zwuQ-l90zsN1xw7Xpz0b6cwwjXVb6tyWdOkfU8rJJFA0s62dRKXnVHzDPZtGcmh_hpjBUx01y7x0EXpK_yLC0CbmgmD6rNNoHge2FOVxZoKgWVnYgqlpzfHBaCiLcES9_MXRjXs9voResHf9GjROVbR7atT147EVTxNYB-wGuQEXvYiA8GOXohNM6j4fh0cB4b1u7nKPcdHAr5vW7nCzG6CMDtKT7WdBWDKK60Cgr04tUxAQ");
        ROLE_TOKENS.put("RECRUITER", "eyJraWQiOiI3ODRjODA5MS0wMzE3LTQ0NjQtYWQwNS05MTg3ZDhjMGIxNTEiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJyZWNydWl0ZXIiLCJleHAiOjE3NzI3NzQwMDMsImlhdCI6MTc3MjYwMTIwMywiYXV0aG9yaXRpZXMiOiJST0xFX1JFQ1JVSVRFUiJ9.oV5T2ysFazmGlluISOkcvfEz8z6p9Cfkx1-etKFOTCti9dqPRrqf6s58MU23KK88Zozl-lG2d_8pPOiijfBUVp8ikNatvl1arZM0_oX9AkpklevTCNsr8BMYMERu-ThtACCwziP26a8lT-ejl1XrZdER1MSDTKbHDFWy3FRr2klY5BN-1lhQM6oxxKBMxPXoVnQyJgBqFV2-kXQtkU5eManeOQMOGOuicVAOgR_WfToH2OFKbdAXqz13J2BiHaAXi6nGkX5p6VhnW7PP_ifTgoTQR8YtW4jXuo49FZzSeo5Gl6fW-RKdcPhEloRs6o74nS-mBQRKc3AUJL-OekE_LA");
        ROLE_TOKENS.put("REPORTER", "eyJraWQiOiI3ODRjODA5MS0wMzE3LTQ0NjQtYWQwNS05MTg3ZDhjMGIxNTEiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJyZXBvcnRlciIsImV4cCI6MTc3Mjc3NDAzMiwiaWF0IjoxNzcyNjAxMjMyLCJhdXRob3JpdGllcyI6IlJPTEVfUkVQT1JURVIifQ.TkUd3m1KSLYpqAiA1BRMD-273x_w9Vcgjx5XQHozdxFexRlSsPOhf31boYN6UFN3BupDKUs8OCyT1BUIOykr-cohOt-zMywTUcfHkxWhhRvx4tPQ7Ki5Xsh1cwXgItcRC7-HnkirUKjA8SyR-P90kc-J7GF5nbeDPN4qWnF0T3ItCQNMWeiZnLbJPIaurCD8ivAUBgzkmszQefQjRcw4B6pSXel_XZ3hgN75ieXyOax2V025gQiRL3ZnBWbEyc-h_7jqn5r8Xxe01me3a-bv7znjUMaw8zW7B5MlhZyEh29MUzZfc5sgPyH-NmfYFyo9jMPTUlWH23-fb9l7ytqViQ");
        ROLE_TOKENS.put("SYSTEM_ADMIN", "eyJraWQiOiI3ODRjODA5MS0wMzE3LTQ0NjQtYWQwNS05MTg3ZDhjMGIxNTEiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJ1c2VyX2FjY183MDIiLCJleHAiOjE3NzI3NzQwODIsImlhdCI6MTc3MjYwMTI4MiwiYXV0aG9yaXRpZXMiOiJST0xFX0FDQURFTVlfTUFOQUdFUixST0xFX0lOU1RSVUNUT1IsUk9MRV9TWVNURU1fQURNSU4ifQ.MhdbKhjPatYoqj4WRPEo6ZcV9eu3vQ3IrZfunGgDIblZnO5JrmfyUwxNDC7pjyd3qLLyRrly1UPlqprEZBUYqpFjcCIjsyB9ftXMDeaRby69qxCUgMOGssmm0ICI4RU4uecdZ4g6dg5iv_GrqDxg4rF3emqBbdpc5Fu8f0Qeb763MjPgC3m-SP43OxaF2dbvAdyH-WmvUfAixu69NI9CHpYrazHGFKNOreOnVd42qjtkkzYbxZXtG_xfun7uUjxme3zh_8Y76hDpkw7w2Ey7VcLkznrLbmDP-fRGA4wX-r_r82FFpPBzD1oC4gqbYvbEkwTGaDUmenA43sSBEwe8RA");
        ROLE_TOKENS.put("TRAINEE", "eyJraWQiOiI3ODRjODA5MS0wMzE3LTQ0NjQtYWQwNS05MTg3ZDhjMGIxNTEiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJ0cmFpbmVlIiwiZXhwIjoxNzcyNzc0MTE4LCJpYXQiOjE3NzI2MDEzMTgsImF1dGhvcml0aWVzIjoiUk9MRV9UUkFJTkVFIn0.lRWKVkM-eLSuin7vgFxKkzBEkkI5d3ARxC5PHie7dQ4caA1zKu-L2HdpUqwy1RhrAtyPcEBCGYoA1cDlgoQbs9LdoCJ5_nFv6ALZUcLpBWRZZl4VVzvBpv7JCDoxDIlm13SJBWvgKgQz8-uQ148Ztjfu3vXj_XnzhHrQF-ytA1lh9KPBFfULWNranoasvS-mEbVW_trLVjDZtXR6jmaayz0nGYmJu-br1kMuA9b9YoLxHds3G0tM1MIUoe3TwNXtGVjBwB-KUB0tGkxVyB-b8Yebfqpgd03UWX3Mmrom8eP-lI5FOYBfFA5q0etbyEQyd0DHJWm_e7QK-Px_VlsKuw");
        ROLE_TOKENS.put("TRAINING_OFFICER", "eyJraWQiOiI3ODRjODA5MS0wMzE3LTQ0NjQtYWQwNS05MTg3ZDhjMGIxNTEiLCJhbGciOiJSUzI1NiJ9.eyJzdWIiOiJ0cmFpbmluZ19vZmZpY2VyIiwiZXhwIjoxNzcyNzc0MTQwLCJpYXQiOjE3NzI2MDEzNDAsImF1dGhvcml0aWVzIjoiUk9MRV9UUkFJTklOR19PRkZJQ0VSIn0.gOL3SbZ-GrGF06gGZPh8uGwmHPFVIyvsW03wVFSxa2ue7eDOgfyXdUy1sKEhEQiPY7KbnMBJxlIEPI_Pf1u4gtdkdEH5_owIinU9MyU64oMaqtRUoQ3qelm3kz8mjOPrlrG61UdFan9Znf_NLllhGNmFox0y9PU8AMFhfV6llmD74RDhTbopvHgC0jezOoAbmjJE-pjawyP8I6QvyS_5czLHepSzQ8XkGqxuRKzQyHzYVgv7FgyvyG_E5lK-uIDPgt_TJyROknZUt38VcKpNExP6Kz6QbqtnOjcTNNY6mFFnRTEu8atgMGirwtXYf1e6R20NSqeMaqF3JQ1lXjRfZw");
    }

    public static void main(String[] args) {
        RestAssured.baseURI = BASE_URL;
        System.out.println("🚀 Bắt đầu load ma trận quyền (RBAC)...");

        Map<String, Map<String, Boolean>> rbacMatrix = loadPermissionsMap();
        System.out.println("✅ Đã nạp thành công bộ phân quyền!");

        System.out.println("🚀 Bắt đầu test API và đánh giá kết quả...");
        try (FileInputStream fis = new FileInputStream(API_EXCEL_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet("API Matrix");
            if (sheet == null) sheet = workbook.getSheetAt(0);

            Row headerRow = sheet.getRow(0);

            int startColumn = 6;
            int headerColIdx = startColumn;
            for (String roleName : ROLE_TOKENS.keySet()) {
                createCell(headerRow, headerColIdx++, roleName + "_Status");
                createCell(headerRow, headerColIdx++, roleName + "_Mess");
                createCell(headerRow, headerColIdx++, roleName + "_Result");
            }

            int totalRows = sheet.getLastRowNum();
            for (int i = 1; i <= totalRows; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                String method = getCellValue(row.getCell(2));
                String endpoint = getCellValue(row.getCell(3));
                String requiredPerm = getCellValue(row.getCell(4));

                if (method.isEmpty() || endpoint.isEmpty()) continue;

                String actualEndpoint = endpoint.replaceAll("\\{.*?\\}", "1");
                System.out.print("Đang chạy dòng " + i + ": [" + requiredPerm + "] " + method + " " + actualEndpoint);

                int dataColIdx = startColumn;
                for (Map.Entry<String, String> entry : ROLE_TOKENS.entrySet()) {
                    String roleName = entry.getKey();
                    Response response = sendRequest(method, actualEndpoint, entry.getValue());

                    if (response == null) {
                        createCell(row, dataColIdx++, "ERROR");
                        createCell(row, dataColIdx++, "Request failed");
                        createCell(row, dataColIdx++, "FAIL ❌");
                        continue;
                    }

                    int statusCode = response.getStatusCode();
                    String responseBody = response.asString();
                    if (responseBody == null || responseBody.trim().isEmpty()) {
                        responseBody = response.getStatusLine();
                    } else if (responseBody.length() > 500) {
                        responseBody = responseBody.substring(0, 500) + "...";
                    }
                    responseBody = responseBody.replace("\n", " ").replace("\r", " ");

                    // ĐÁNH GIÁ KẾT QUẢ PASS/FAIL
                    boolean hasAccess = checkExpectedAccess(rbacMatrix, requiredPerm, roleName);
                    String resultEvaluation;

                    if (hasAccess) {
                        // CÓ QUYỀN -> Trạng thái KHÁC 401 và 403 (tức là gọi thành công) -> PASS
                        resultEvaluation = (statusCode != 401 && statusCode != 403) ? "PASS ✅" : "FAIL ❌";
                    } else {
                        // KHÔNG CÓ QUYỀN -> Bắt buộc bị chặn (401 hoặc 403) -> PASS
                        resultEvaluation = (statusCode == 401 || statusCode == 403) ? "PASS ✅" : "FAIL ❌";
                    }

                    createCell(row, dataColIdx++, String.valueOf(statusCode));
                    createCell(row, dataColIdx++, responseBody);
                    createCell(row, dataColIdx++, resultEvaluation);
                }
                System.out.println(" -> OK!");
            }

            for (int col = startColumn; col < (startColumn + ROLE_TOKENS.size() * 3); col++) {
                if ((col - startColumn) % 3 != 1) {
                    sheet.setColumnWidth(col, 4000);
                }
            }

            try (FileOutputStream fos = new FileOutputStream(EXCEL_OUT_PATH)) {
                workbook.write(fos);
            }
            System.out.println("✅ HOÀN THÀNH! Kết quả đã chuẩn xác, vui lòng mở: " + EXCEL_OUT_PATH);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- HÀM LOAD FILE ROLE PERMISSION ---
    private static Map<String, Map<String, Boolean>> loadPermissionsMap() {
        Map<String, Map<String, Boolean>> rbac = new HashMap<>();
        try (FileInputStream fis = new FileInputStream(PERM_EXCEL_PATH);
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheetAt(0);
            Row headerRow = sheet.getRow(0);

            Map<Integer, String> colToRoleMap = new HashMap<>();
            for (int j = 3; j < headerRow.getLastCellNum(); j++) {
                String rawHeader = getCellValue(headerRow.getCell(j));
                if (!rawHeader.isEmpty()) {
                    String roleKey = rawHeader.trim().toUpperCase().replace(" ", "_");
                    colToRoleMap.put(j, roleKey);
                }
            }

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                String permCode = getCellValue(row.getCell(1));
                if (permCode.isEmpty()) continue;

                // CHUẨN HÓA KEY TỪ FILE PERMISSION (VD: REPORT:VIEW -> REPORT_VIEW)
                String normalizedStoreKey = permCode.replace(":", "_").trim();

                Map<String, Boolean> roleAccess = new HashMap<>();
                for (Map.Entry<Integer, String> entry : colToRoleMap.entrySet()) {
                    String scopeValue = getCellValue(row.getCell(entry.getKey()));
                    roleAccess.put(entry.getValue(), !scopeValue.isEmpty());
                }
                rbac.put(normalizedStoreKey, roleAccess);
            }
        } catch (Exception e) {
            System.err.println("❌ Lỗi đọc file permission!");
        }
        return rbac;
    }

    // --- HÀM KIỂM TRA QUYỀN ĐÃ ĐƯỢC CHUẨN HÓA ---
    private static boolean checkExpectedAccess(Map<String, Map<String, Boolean>> rbacMatrix, String requiredPerm, String roleName) {
        if (requiredPerm == null || requiredPerm.trim().isEmpty() || requiredPerm.equalsIgnoreCase("N/A") || requiredPerm.equalsIgnoreCase("PERMIT_ALL")) {
            return true;
        }

        // CHUẨN HÓA KEY TỪ FILE API MATRIX (VD: REPORT_VIEW_EXPR -> REPORT_VIEW)
        String normalizedSearchKey = requiredPerm.replace("_EXPR", "").replace(":", "_").trim();

        Map<String, Boolean> rolesForPerm = rbacMatrix.get(normalizedSearchKey);
        if (rolesForPerm != null) {
            return rolesForPerm.getOrDefault(roleName, false);
        }

        return false;
    }

    private static Response sendRequest(String method, String endpoint, String token) {
        RequestSpecification request = RestAssured.given()
                .redirects().follow(false)
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .body("{}");
        try {
            switch (method.toUpperCase()) {
                case "GET": return request.get(endpoint);
                case "POST": return request.post(endpoint);
                case "PUT": return request.put(endpoint);
                case "DELETE": return request.delete(endpoint);
                case "PATCH": return request.patch(endpoint);
                default: return request.get(endpoint);
            }
        } catch (Exception e) {
            return null;
        }
    }

    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        cell.setCellType(CellType.STRING);
        return cell.getStringCellValue().trim();
    }

    private static void createCell(Row row, int column, String value) {
        Cell cell = row.getCell(column);
        if (cell == null) cell = row.createCell(column);
        cell.setCellValue(value);
    }
}