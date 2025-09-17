public class XpayToPayDAdapter implements PayD {
    private Xpay xpay;

    public XpayToPayDAdapter(Xpay xpay) {
        this.xpay = xpay;
    }

    public long getCreditCardNo() {
        return Long.parseLong(xpay.getCreditCardNo());
    }

    public String getCardOwnerName() {
        return xpay.getCustomerName();
    }

    public String getCardExpMonthYear() {
        return xpay.getCardExpMonth() + "/" + xpay.getCardExpYear();
    }

    public Integer getCVVNo() {
        return xpay.getCardCVVNo().intValue();
    }

    public Double getTotalAmount() {
        return xpay.getAmount();
    }

    public void setCreditCardNo(long creditCardNo) {
        xpay.setCreditCardNo(String.valueOf(creditCardNo));
    }

    public void setCardOwnerName(String cardOwnerName) {
        xpay.setCustomerName(cardOwnerName);
    }

    public void setCardExpMonthYear(String cardExpMonthYear) {
        String[] parts = cardExpMonthYear.split("/");
        xpay.setCardExpMonth(parts[0]);
        xpay.setCardExpYear(parts[1]);
    }

    public void setCVVNo(Integer cVVNo) {
        xpay.setCardCVVNo(cVVNo.shortValue());
    }

    public void setTotalAmount(Double totalAmount) {
        xpay.setAmount(totalAmount);
    }
}
