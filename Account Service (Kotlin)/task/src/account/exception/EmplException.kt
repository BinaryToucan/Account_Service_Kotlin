package account.exception

class EmplNotFoundException: AppException(ErrorCode.EMPL_NOT_FOUND)

class PaymentExistException: AppException(ErrorCode.PAYMENT_EXIST)