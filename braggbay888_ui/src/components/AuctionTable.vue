
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Auctions</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalAuctions = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalAuctions">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Auction</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="AuctionId" type="text" placeholder="Enter AuctionId" v-model="auctionToAdd.auctionId"></base-input>
  <base-input label="StartDate" type="text" placeholder="Enter StartDate" v-model="auctionToAdd.startDate"></base-input>
  <base-input label="EndDate" type="text" placeholder="Enter EndDate" v-model="auctionToAdd.endDate"></base-input>
  <base-input label="StartingBid" type="text" placeholder="Enter StartingBid" v-model="auctionToAdd.startingBid"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Auctions</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columns" :data-source="auctions" :row-key="record => record.AuctionId" :pagination="pagination"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="auctionId" slot-scope="dataIndex">
	              	<router-link  :to="`/auction/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <AuctionPictureView :auctions="auctions" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import AuctionService from "../services/AuctionService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import AuctionPictureView from './AuctionPictureView.vue';


const auctionsColumns = [
  "auctionId",
  "auctionId"
]

export default {
  props: {
    auctions: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    AuctionPictureView
  },

  data() {
    return {
      modalAuctions: false,
        isTableView: false,

      columns: [
        {
          title: 'Auction Id',
		dataIndex: 'auctionId',
          visible: true,
          scopedSlots: { customRender: 'auctionId' },
          sorter: true
          //sorter: (a, b) => a.auctionId - b.auctionId,
          //sorter: (a, b) => a.auctionId.localeCompare(b.auctionId),
        },
        {
          title: 'Start Date',
		dataIndex: 'startDate',
          visible: true,
          scopedSlots: { customRender: 'startDate' },
          sorter: true
          //sorter: (a, b) => a.startDate - b.startDate,
          //sorter: (a, b) => a.startDate.localeCompare(b.startDate),
        },
        {
          title: 'End Date',
		dataIndex: 'endDate',
          visible: true,
          scopedSlots: { customRender: 'endDate' },
          sorter: true
          //sorter: (a, b) => a.endDate - b.endDate,
          //sorter: (a, b) => a.endDate.localeCompare(b.endDate),
        },
        {
          title: 'Starting Bid',
		dataIndex: 'startingBid',
          visible: true,
          scopedSlots: { customRender: 'startingBid' },
          sorter: true
          //sorter: (a, b) => a.startingBid - b.startingBid,
          //sorter: (a, b) => a.startingBid.localeCompare(b.startingBid),
        },
      ],
      pagination: {
        current: 1,
        pageSize: 50,
        total: 0,
        showSizeChanger: true,
        showQuickJumper: true,
        showTotal: (total) => `Total ${total} auctions`,
      },

      auctions: [],
      auctionToAdd: {},

      auctionsTable: {
        columns: [...auctionsColumns],
        data: [],
      },

      // New properties for sorting and searching
      sortBy: 'auctionId',           // Column to sort by
      sortOrder: 'asc',     // Sort order (asc or desc)
      searchLoading: false, // Initialize searchLoading property


    };
  },

  watch: {
	  searchQuery: {
		handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
		immediate: true, // Trigger immediately when the component is mounted
      },
	  page(newPage) {
	    this.pagination.current = newPage;
	  },
	  totalElements(newTotal) {
	    this.pagination.total = newTotal;
	  },
	  pageSize(newSize) {
	    this.pagination.pageSize = newSize;
	  },
  },

  methods: {

    async renderAuctionsTable() {
      this.searchLoading = true; // Set searchLoading to true while fetching data
      this.searchLoading = false;

      this.pagination.total = this.totalElements;
      this.pagination.current = this.page;

      let auctionsTableData = [];
      for (let i = 0; i < this.auctions.length; i++) {
        auctionsTableData.push({
          id: i,
          auctionId: this.auctions[i].auctionId,
          auctionId: this.auctions[i].auctionId,
        });

      }
      this.searchLoading = false;
    },

	handleSizeChange(current, size) {
      
      this.pagination.pageSize = size;
      this.pagination.current = 1; // Reset to the first page
      
      this.$root.$emit('selectedPageSizeChanged', size);
      
    },	

    async onTableChange(page) {

      if (page) {
      	console.log("setting pagination");
      	console.log(page);
        this.pagination.current = page;
      }

      this.handleTableChanged()
    },

	handleTableChanged() {
		this.$emit('get-all-auctions',this.sortBy,this.sortOrder,this.pagination.current-1,this.pagination.pageSize);
	},
	
	initializeColumns() {
        this.columns = this.columns.filter(item => item.visible);
    },

    routingToUserDetail(id) {
      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
    },
    routingToItemDetail(id) {
      this.$router.push({ name: 'ItemDetail', params: { itemId: id.toString() }})
    },
    routingToCategoryDetail(id) {
      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
    },
    routingToBidDetail(id) {
      this.$router.push({ name: 'BidDetail', params: { bidId: id.toString() }})
    },
    routingToOrderDetail(id) {
      this.$router.push({ name: 'OrderDetail', params: { orderId: id.toString() }})
    },
    routingToPaymentDetail(id) {
      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
    },
    routingToFeedbackDetail(id) {
      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
    },
    routingToAuctionDetail(id) {
      this.$router.push({ name: 'AuctionDetail', params: { auctionId: id.toString() }})
    },
    routingToShoppingCartDetail(id) {
      this.$router.push({ name: 'ShoppingCartDetail', params: { shoppingCartId: id.toString() }})
    },
    routingToCartItemDetail(id) {
      this.$router.push({ name: 'CartItemDetail', params: { cartItemId: id.toString() }})
    },
    routingToWishlistDetail(id) {
      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
    },
    routingToWishlistItemDetail(id) {
      this.$router.push({ name: 'WishlistItemDetail', params: { wishlistItemId: id.toString() }})
    },
    routingToMessageDetail(id) {
      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
    },
    routingToNotificationDetail(id) {
      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
    },
    routingToAddressDetail(id) {
      this.$router.push({ name: 'AddressDetail', params: { addressId: id.toString() }})
    },
    routingToShippingDetail(id) {
      this.$router.push({ name: 'ShippingDetail', params: { shippingId: id.toString() }})
    },
    routingToInvoiceDetail(id) {
      this.$router.push({ name: 'InvoiceDetail', params: { invoiceId: id.toString() }})
    },
    routingToReviewDetail(id) {
      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
    },
    routingToReturnRequestDetail(id) {
      this.$router.push({ name: 'ReturnRequestDetail', params: { returnRequestId: id.toString() }})
    },
    routingToRefundDetail(id) {
      this.$router.push({ name: 'RefundDetail', params: { refundId: id.toString() }})
    },
    
    toggleView() {
      this.isTableView = !this.isTableView;
    },
	
	async handleAddSubmitted() {
      this.modalAuctions = false;

      const currentDate = new Date().getTime();
      this.auctionToAdd.created = currentDate;

      const jsonData = JSON.stringify(this.auctionToAdd);
      console.log(jsonData);
      
      const res = await AuctionService.addAuction(jsonData);

      if (res.status === 200) {
        this.$notify({
          component: NotificationTemplate,
          icon: "tim-icons icon-bell-55",
          type: "success",
          timeout: 3000,
        });
      }
	},
	
	formatTime(dateString) {
      if(dateString !== null){
        const date = new Date(dateString);
      return `${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')}-${date.getFullYear()} ${date.getHours().toString().padStart(2, '0')}:${date.getMinutes().toString().padStart(2, '0')} EST`;
      }
      // Format the date here as needed, for example:
    },  
    
 formatDate(dateString) {
    if (dateString !== null) {
	    const date = new Date(dateString);
	    const months = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];
	    const day = String(date.getDate()).padStart(2, '0');
	    const monthAbbreviation = months[date.getMonth()];
	    const year = date.getFullYear();
	    return `${day} ${monthAbbreviation} ${year}`;
  	}
  	// Handle the case when dateString is null or invalid
  	return '';
    
   },

  },
  mounted() {
  	this.initializeColumns();
    this.renderAuctionsTable();
  }
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.auction-link {
	color: #11ba81;
}

</style>
