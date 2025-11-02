/**
 * CustomerContractConditionImportDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 14-02-2018
 */
Ext.define('PSAFS.view.admin.customer.CustomerContractConditionImportDialogViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerContractConditionImportDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

    stores: {},

	formulas: {
		minDate:{
			bind: '{dialogRecord.conditionStartDate}',
			get: function (conditionStartDate) {
				return conditionStartDate;
			}
		},

		maxDate: {
			bind: '{dialogRecord.conditionEndDate}',
			get: function (conditionEndDate) {
				return conditionEndDate;
			}
		}
	},

    data: {
		importBtnText: null,
		dialogRecord: null
    }
});