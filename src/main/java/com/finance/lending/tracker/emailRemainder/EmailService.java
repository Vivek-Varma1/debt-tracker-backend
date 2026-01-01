package com.finance.lending.tracker.emailRemainder;


import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendLoanReminderForMultipleLoans(
            String borrowerEmail,
            String borrowerName,
            String lenderName,
            List<LoanReminderItem> loans
    ) {

        double totalOutstanding = loans.stream()
                .mapToDouble(LoanReminderItem::getAmount)
                .sum();

        StringBuilder loanRows = new StringBuilder();

        for (LoanReminderItem loan : loans) {
            loanRows.append("""
            <tr>
              <td style="padding: 10px; border: 1px solid #e5e7eb;">%s</td>
              <td style="padding: 10px; border: 1px solid #e5e7eb;">₹%.2f</td>
              <td style="padding: 10px; border: 1px solid #e5e7eb;">%s</td>
              <td style="padding: 10px; border: 1px solid #e5e7eb;">%s</td>
            </tr>
        """.formatted(
                    loan.getLoanReference(),
                    loan.getAmount(),
                    loan.getTakenDate(),
                    loan.getDueDate()
            ));
        }

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(borrowerEmail);
            helper.setSubject("Loan Repayment Summary & Reminder");

            String htmlContent = """
        <div style="font-family: 'Segoe UI', Arial, sans-serif; background-color: #f5f6f8; padding: 30px;">
          <div style="max-width: 720px; margin: auto; background: #ffffff; border-radius: 10px;
                      box-shadow: 0 2px 10px rgba(0,0,0,0.08); border: 1px solid #e5e7eb;">

            <div style="background-color: #2563eb; padding: 22px; text-align: center;">
              <h1 style="color: #ffffff; font-size: 22px; margin: 0;">
                Loan Repayment Summary
              </h1>
            </div>

            <div style="padding: 30px; color: #111827;">
              <p style="font-size: 16px;">Dear <strong>%s</strong>,</p>

              <p style="font-size: 15px; color: #374151;">
                This is a friendly reminder regarding the outstanding loans you have
                taken from <strong>%s</strong>.
              </p>

              <table style="width: 100%%; border-collapse: collapse; margin-top: 20px; font-size: 14px;">
                <thead>
                  <tr style="background-color: #f3f4f6;">
                    <th style="padding: 10px; border: 1px solid #e5e7eb;">Loan Ref</th>
                    <th style="padding: 10px; border: 1px solid #e5e7eb;">Amount</th>
                    <th style="padding: 10px; border: 1px solid #e5e7eb;">Taken On</th>
                    <th style="padding: 10px; border: 1px solid #e5e7eb;">Due Date</th>
                  </tr>
                </thead>
                <tbody>
                  %s
                </tbody>
              </table>

              <div style="margin-top: 25px; padding: 15px; background-color: #f9fafb;
                          border: 1px solid #e5e7eb; border-radius: 8px;">
                <p style="font-size: 16px; margin: 0;">
                  <strong>Total Outstanding Amount:</strong>
                  ₹%.2f
                </p>
              </div>

              <p style="margin-top: 20px; font-size: 15px; color: #374151;">
                Kindly arrange repayment at your convenience. If you have already
                settled any of these loans, please ignore this reminder.
              </p>

              <p style="margin-top: 25px;">
                Warm regards,<br>
                <strong>%s</strong>
              </p>
            </div>

            <div style="background-color: #f9fafb; padding: 16px; text-align: center;
                        font-size: 13px; color: #6b7280;">
              This is an automated reminder email.
            </div>

          </div>
        </div>
        """.formatted(
                    borrowerName,
                    lenderName,
                    loanRows.toString(),
                    totalOutstanding,
                    lenderName
            );

            helper.setText(htmlContent, true);
            mailSender.send(message);

        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send loan reminder email", e);
        }
    }
    public void sendLoanTakenEmail(
            String borrowerEmail,
            String borrowerName,
            String lenderName,
            BigDecimal principalAmount,
            BigDecimal interestRate,
            String loanDate
    ) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(borrowerEmail);
            helper.setSubject("Loan Confirmation Details");

            String htmlContent = """
        <div style="font-family: 'Segoe UI', Arial, sans-serif; background-color: #f5f6f8; padding: 30px;">
          <div style="max-width: 650px; margin: auto; background: #ffffff; border-radius: 10px;
                      box-shadow: 0 2px 10px rgba(0,0,0,0.08); border: 1px solid #e5e7eb;">

            <div style="background-color: #16a34a; padding: 22px; text-align: center;">
              <h1 style="color: #ffffff; font-size: 22px; margin: 0;">
                Loan Confirmation
              </h1>
            </div>

            <div style="padding: 30px; color: #111827;">
              <p style="font-size: 16px;">Dear <strong>%s</strong>,</p>

              <p style="font-size: 15px; color: #374151;">
                This email is to confirm that you have received a loan from
                <strong>%s</strong> with the following details:
              </p>

              <div style="background-color: #f9fafb; border-radius: 8px; padding: 18px;
                          margin: 20px 0; border: 1px solid #e5e7eb;">
                <p style="margin: 6px 0;"><strong>Loan Amount:</strong> ₹%.2f</p>
                <p style="margin: 6px 0;"><strong>Interest Rate:</strong> %.2f%%</p>
                <p style="margin: 6px 0;"><strong>Loan Date:</strong> %s</p>
              </div>

              <p style="font-size: 15px; color: #374151;">
                Please keep this email for your reference. If you have any questions
                regarding this loan, feel free to contact the lender.
              </p>

              <p style="margin-top: 25px;">
                Best regards,<br>
                <strong>%s</strong>
              </p>
            </div>

            <div style="background-color: #f9fafb; padding: 16px; text-align: center;
                        font-size: 13px; color: #6b7280;">
              This is an automated confirmation email.
            </div>

          </div>
        </div>
        """.formatted(
                    borrowerName,
                    lenderName,
                    principalAmount,
                    interestRate,
                    loanDate,
                    lenderName
            );

            helper.setText(htmlContent, true);
            mailSender.send(message);

        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send loan confirmation email", e);
        }
    }

}
