import { postData } from '../../utils/AxiosUtil';
import { LoginAccount } from '../../screens/signin/model/LoginAccount';
import { LoginResponse } from '../../utils/models/CommonTypes';
import { ResponseData } from '../../utils/models/ResponseTypes';
import Constants from '../../utils/Constants';
export default {
  login(account: LoginAccount): ResponseData<LoginResponse> {
    return postData<LoginAccount, LoginResponse>({
      url: Constants.ACCOUNT_API_LOGIN,
      data: account,
    });
  },
};
