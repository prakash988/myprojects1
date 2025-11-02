/**
 * ContractConditionGenerationDialogController
 *
 * @author Sreeraj Rajappan
 * @since 14-08-2018
 */
Ext.define('PSAFS.view.admin.common.ContractConditionGenerationDialogController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.psafsContractConditionGenerationDialogController',

	requires: [
		'BC.utils.MessageUtils',
		'BC.utils.ResourceUtils'
	],

	onShow: function () {
		this.getStore('selectedCustomerContractTypeListStore').removeAll();
	},

	onShowSearchContractTypeList: function (multiSelector) {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('availableCustomerContractTypeListStore');

		multiSelector.onShowSearch.call(multiSelector);
		if (store && !store.isLoaded()) {
			store.reload();
		}
	},

	onContractConditionGenDialogOk: function () {
		var dlg = this.getView(),
			vm = this.getViewModel(),
			/**
			 * @type {PSAFS.admin.report.CarModelSetConditionTemplateDataITO}
			 */
			templateGenITO = {},
			selectedCustomerContractTypeListStore = vm.getStore('selectedCustomerContractTypeListStore'),
			contractTypeList = [],
			selectedTemplateType = vm.get('selectedTemplateType'),
			templateType = Ext.isObject(selectedTemplateType) ? selectedTemplateType.id : selectedTemplateType;

			if(selectedCustomerContractTypeListStore.getRange().length ===0 || Ext.isEmpty(selectedTemplateType)){
			    BC.utils.MessageUtils.showFormIsInvalid();
			    return;
            }

		selectedCustomerContractTypeListStore.each(function (record) {
			contractTypeList.push(record.id);
		});

		templateGenITO.templateType = templateType;
		templateGenITO.carModelSetId = dlg.carModelSetId;
		templateGenITO.customerContractTypeList = contractTypeList;

		BC.utils.ResourceUtils.generateAndDownloadDocument({
			refreshType: 'wait',
			context: { mandantContext: vm.get('mandantContext') },
			requestConfig: {
				url: 'admin/generateCarModelSetConditionTemplate.json',
				params: BC.utils.RequestUtils.encodeRequestParams(templateGenITO)
			}
		}, true);

		dlg.hide();
	},

	onContractConditionGenDialogClose: function () {
		var dlg = this.getView(),
			vm = this.getViewModel();

		vm.getStore('selectedCustomerContractTypeListStore').removeAll();
		dlg.hide();
	}
});