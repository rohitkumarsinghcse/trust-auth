package com.vistaworld.trustauth.service.impl;

import com.vistaworld.trustauth.entity.Account;
import com.vistaworld.trustauth.exception.DataNotFoundException;
import com.vistaworld.trustauth.helper.EmailHelper;
import com.vistaworld.trustauth.helper.RedisHelper;
import com.vistaworld.trustauth.request.CreateAccountProfileRequest;
import org.springframework.stereotype.Service;
import com.vistaworld.trustauth.mapper.AuthMapper;
import com.vistaworld.trustauth.repository.AuthRepository;
import com.vistaworld.trustauth.service.AuthService;
import lombok.RequiredArgsConstructor;

import java.time.Duration;
import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthMapper mapper;
    private final RedisHelper redisHelper;
    private final AuthRepository repository;
    private final EmailHelper emailHelper;


    @Override
    public UUID create(CreateAccountProfileRequest request) {
        Optional<Account> account =
                repository.findByUsernameIgnoreCase(request.getUsername());

        if (account.isPresent()) {
            throw new DataNotFoundException("");
        }


        return null;
    }

    private void sendMail() {
        String[] to = new String[]{
                // "rohitsonali18@gmail.com",
                "tosandycse@gmail.com",
                "atrk8765@gmail.com"
        };
        try {
            emailHelper.sendEmail(to, null, null, "Love", null, "\n" +
                    "<!DOCTYPE html>\n" +
                    "<html>\n" +
                    "<head>\n" +
                    "    <meta charset=\"UTF-8\">\n" +
                    "    <title>Welcome to InvoicePro</title>\n" +
                    "</head>\n" +
                    "<body style=\"margin:0; padding:0; background:#f1f5f9;\n" +
                    "             font-family:Arial,sans-serif;\">\n" +
                    "\n" +
                    "<table width=\"100%\" cellpadding=\"0\" cellspacing=\"0\"\n" +
                    "       style=\"padding:30px 10px;\">\n" +
                    "<tr>\n" +
                    "<td align=\"center\">\n" +
                    "\n" +
                    "<table width=\"600\" cellpadding=\"0\" cellspacing=\"0\"\n" +
                    "       style=\"background:#ffffff; border-radius:12px;\n" +
                    "              overflow:hidden;\">\n" +
                    "\n" +
                    "    <tr>\n" +
                    "        <td align=\"center\"\n" +
                    "            style=\"background:#172554; padding:30px;\">\n" +
                    "            <h1 style=\"color:#ffffff; margin:0;\">\n" +
                    "                InvoicePro\n" +
                    "            </h1>\n" +
                    "            <p style=\"color:#bfdbfe; font-size:12px;\">\n" +
                    "                SMART INVOICING. SIMPLE BUSINESS.\n" +
                    "            </p>\n" +
                    "        </td>\n" +
                    "    </tr>\n" +
                    "\n" +
                    "    <tr>\n" +
                    "        <td style=\"padding:35px 30px; color:#334155;\">\n" +
                    "\n" +
                    "            <h2 style=\"color:#172554;\">\n" +
                    "                Welcome aboard!\n" +
                    "            </h2>\n" +
                    "\n" +
                    "            <p>Hello <b th:text=\"${name}\">User</b>,</p>\n" +
                    "\n" +
                    "            <p>\n" +
                    "                We're excited to have you with us!\n" +
                    "                Your account has been successfully created.\n" +
                    "            </p>\n" +
                    "\n" +
                    "            <p>\n" +
                    "                You can now log in and start managing your\n" +
                    "                invoices, customers and payments.\n" +
                    "            </p>\n" +
                    "\n" +
                    "            <table width=\"100%\" cellpadding=\"0\" cellspacing=\"0\">\n" +
                    "                <tr>\n" +
                    "                    <td align=\"center\" style=\"padding:25px;\">\n" +
                    "                        <a th:href=\"${loginUrl}\"\n" +
                    "                           href=\"https://example.com/login\"\n" +
                    "                           style=\"background:#2563eb;\n" +
                    "                                  color:#ffffff;\n" +
                    "                                  padding:14px 30px;\n" +
                    "                                  text-decoration:none;\n" +
                    "                                  border-radius:6px;\n" +
                    "                                  font-weight:bold;\">\n" +
                    "                            Get Started\n" +
                    "                        </a>\n" +
                    "                    </td>\n" +
                    "                </tr>\n" +
                    "            </table>\n" +
                    "\n" +
                    "            <p style=\"font-size:13px; color:#64748b;\">\n" +
                    "                If you have any questions, feel free to\n" +
                    "                contact our support team.\n" +
                    "            </p>\n" +
                    "\n" +
                    "        </td>\n" +
                    "    </tr>\n" +
                    "\n" +
                    "    <tr>\n" +
                    "        <td align=\"center\"\n" +
                    "            style=\"background:#f8fafc; padding:20px;\n" +
                    "                   color:#94a3b8; font-size:12px;\">\n" +
                    "            © 2026 InvoicePro. All rights reserved.\n" +
                    "        </td>\n" +
                    "    </tr>\n" +
                    "\n" +
                    "</table>\n" +
                    "</td>\n" +
                    "</tr>\n" +
                    "</table>\n" +
                    "\n" +
                    "</body>\n" +
                    "</html>\n");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
