    package com.weiwei.xmservice.common;

    public class Result {
        private String code;
        private String msg;
        private Object data;

        public Result(String code, String msg, Object data) {
            this.code = code;
            this.msg = msg;
            this.data = data;
        }

        public Result(String code, String msg) {
            this.code = code;
            this.msg = msg;
        }

        public static Result success(Object data) {
            return new Result("200", "成功", data);
        }
        public static Result success() {
            return new Result("200", "成功");
        }

        public static Result error() {
            return new Result("500", "错误", null);
        }

        public static Result error(String code, String msg) {
            return new Result(code, msg);
        }

        public Result() {
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public Object getData() {
            return data;
        }

        public void setData(Object data) {
            this.data = data;
        }
    }
