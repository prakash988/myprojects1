/**
 * Chat Tab Model
 *
 * @author bretislav.kindl
 * @since 31.08.2022
 */
Ext.define('PSAFS.view.request.chat.ChatTabModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsChatTabModel',

    stores: {},

    formulas: {
        title: {
            bind: '{chatData}',
            get: function (requestData) {
                if(requestData && requestData.hasOwnProperty('subject')){
                    return requestData.subject
                }
                return 'Question';
            }
        }
    },

    data: {
        financialApprovalRequestId: null,
        chatData: null,
        message: null
    }
});