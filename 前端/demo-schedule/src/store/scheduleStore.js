/**
 * 专门用于存储用户状态信息的pinia
 */

import {defineStore} from 'pinia'

export const defineSchedule=defineStore(
    "scheduleList",
    {
        state:()=>{
            return{
                itemList:[
                    
                ]
            }
        },
        getters:{

        },
        actions:{
            
        }
    }
)