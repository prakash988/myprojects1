/**
 * Request Tab View Model
 *
 * @author bretislav.kindl
 * @since 19.08.2022
 */
Ext.define('PSAFS.view.request.RequestTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsRequestTabModel',

    requires: [
        'BC.utils.DateUtils'
    ],

    stores: {},

    formulas: {
        title: {
            bind: '{requestData}',
            get: function (requestData) {
                let output = 'Request';
                if(requestData && requestData.hasOwnProperty('authorizationCode')){
                    output += ' ';
                    output += requestData.authorizationCode;
                }
                return output;
            }
        },
        envisagedReturnValue: {
            bind: '{requestData}',
            get: function (requestData) {
                if(!requestData){
                    return '';
                }
                if(requestData.hasOwnProperty('envisagedReturnSince') && requestData.hasOwnProperty('envisagedReturnUntil')){
                    return BC.utils.DateUtils.formatDate(requestData.envisagedReturnSince, BC.utils.DateUtils.formats.DATE_ONLY) + ' - ' + BC.utils.DateUtils.formatDate(requestData.envisagedReturnUntil, BC.utils.DateUtils.formats.DATE_ONLY);
                }
            }
        },
        scheduledDeliveryValue: {
            bind: '{requestData}',
            get: function (requestData) {
                if(!requestData){
                    return '';
                }
                if(requestData.hasOwnProperty('scheduledDeliverySince') && requestData.hasOwnProperty('scheduledDeliveryUntil')){
                    return BC.utils.DateUtils.formatDate(requestData.scheduledDeliverySince, BC.utils.DateUtils.formats.DATE_ONLY) + ' - ' + BC.utils.DateUtils.formatDate(requestData.scheduledDeliveryUntil, BC.utils.DateUtils.formats.DATE_ONLY);
                }
            }
        }
    },

    data: {
        financialApprovalAuthorizationId: null,
        /**
         * @type {PSAFS.finance.approval.authorization.request.FinancialApprovalAuthorizationRequestOTO|null} requestData
         */
        requestData: null
    }
});