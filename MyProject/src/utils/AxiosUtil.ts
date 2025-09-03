import axios from 'axios';
import { ResponseData } from './models/ResponseTypes';

type RequestBodyType<T> = {
  url: string;
  data?: T;
  timeout?: number;
};
const BASE_URL = 'http://localhost:8080';
const axiosBase = axios.create({ baseURL: BASE_URL, timeout: 5000 });

export async function postData<D, R>({
  url,
  data,
  timeout,
}: RequestBodyType<D>): Promise<ResponseData<R>> {
  return post<D, ResponseData<R>>({ url, data, timeout });
}

export async function postForm<D, R>({
  url,
  data,
  timeout,
}: RequestBodyType<D>): Promise<ResponseData<R>> {
  const response = await axiosBase.postForm(url, data, { timeout });
  return response.data as ResponseData<R>;
}
async function post<D, R>({
  url,
  data,
  timeout,
}: RequestBodyType<D>): Promise<R> {
  const response = await axiosBase.post(url, data, { timeout });
  console.log('response :', response.data.result);
  return response.data.result as R;
}
