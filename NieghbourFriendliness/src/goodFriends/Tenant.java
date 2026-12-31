package goodFriends;

public class Tenant {



        private String fullName;
        private String tenantId;
        private String phoneNumber;
        private String roomNumber;
        private String email;

        public Tenant(String tenantId, String fullName, String phoneNumber,
                  String roomNumber, String email){

            this.tenantId = tenantId;
            this.fullName = fullName;
            this.phoneNumber = phoneNumber;
            this.roomNumber = roomNumber;
            this.email = email;

        }


        public String getPhoneNumber() {

            return phoneNumber;
        }

        public void setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }


        public String getTenantId() {

            return tenantId;
        }


        public void setTenantId(String tenantId) {

            this.tenantId = tenantId;
        }

        public String getFullName() {

            return fullName;
        }


        public void setFullName(String fullName) {

            this.fullName = fullName;
        }


        public String getRoomNumber() {

            return roomNumber;
        }

        public void setRoomNumber(String roomNumber) {

            this.roomNumber = roomNumber;
        }


        public String getEmail() {

            return email;
        }

        public void setEmail(String email) {

            this.email = email;
        }


}
