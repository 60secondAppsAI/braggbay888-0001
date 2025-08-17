<template> 


    <div>
        <div class="row card-container">
            <div class="col returnRequest-card" v-for="returnRequest in returnRequests" :key="returnRequest.returnRequestId">
                <div class="returnRequest-info">
                
                         <div class="returnRequest-image">
                            <img :src="require('@/assets/a01.png')" alt="ReturnRequest image" class="returnRequest-img" />
                        </div>

        		<div class="returnRequest-name"><a :href="'#returnRequest/' +  returnRequest.returnRequestId"  target="_blank" class="returnRequest-link">{{ returnRequest.requestDate }}</a></div>
		  	        		<div class="returnRequest-detail">{{ returnRequest.status }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        returnRequests: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.returnRequest-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.returnRequest-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.returnRequest-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.returnRequest-info {
    margin-top: 0px;
}

.returnRequest-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.returnRequest-details p {
    margin-top: 0px;
    text-align: left;
}

.returnRequest-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.returnRequest-image {
	height: 200px;

}

.returnRequest-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
