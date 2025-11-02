/**
 * CustomerContractConditionImportDialogController
 *
 * @author Sreeraj Rajappan
 * @since 14-02-2018
 */
Ext.define('PSAFS.view.admin.customer.CustomerContractConditionImportDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerContractConditionImportDialogController',

	requires: [
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n'
	],

	onRefresh: function () {
	},

	onShow: function (dlg) {
		var me = this,
			vm = me.getViewModel();

		dlg.isValidation ? vm.set('importBtnText', PSAFS.i18n.text.admin.customer.btn.label.VALIDATECONDITIONS) : vm.set('importBtnText', PSAFS.i18n.text.admin.customer.btn.label.IMPORTCONDITIONS);
		vm.notify();
	},


	onActionBtnClick: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.admin.CustomerContractConditionImportDataITO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord'),
			/**
			 * @type {PSAFS.admin.CustomerContractConditionImportDataITO} dialogRecord
			 */
			params = {},
			form = dlg.getForm(),
			successFn;

		if (!form.isValid()){
			return;
		}

		params.conditionStartDate = dialogRecord.conditionStartDate;
		params.conditionEndDate = dialogRecord.conditionEndDate;
		params['mandantContext'] = vm.get('mandantContext');

		if (dlg.isValidation) {
			successFn = function (docId) {

				params.documentId = docId;

				BC.utils.ResourceUtils.generateAndDownloadDocument({

					context: { mandantContext: vm.get('mandantContext') },
					requestConfig: {
						url: 'admin/validateCustomerContractConditionData.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						method: 'GET'
					}

				}, true);
				dlg.hide();
			}
		}
		else {
			successFn = function (docId) {
				params.documentId = docId;

				Ext.Msg.confirm(PSAFS.i18n.text.admin.customer.title.CUSTOMERCONTRACTCONDITIONIMPORT, PSAFS.i18n.text.admin.customer.msg.CONTRACTCONDITIONIMPORTCONFIRMATION,
					function (btn) {
						if (btn === 'yes') {

							dlg.setLoading();

							BC.utils.RequestUtils
								.ajax({
									url: 'admin/importCustomerContractConditionData.json',
									params: BC.utils.RequestUtils.encodeRequestParams(params),
									tContext: vm.get('tContext'),
									context: {
										mandantContext: vm.get('mandantContext')
									}
								})
								.then(function (result) {
										if (result.success) {
											dlg.hide();
										}
										dlg.setLoading(false);
									}
								).always(dlg.setLoading.bind(dlg, false))
								.done();
						}
					});
			}
		}

		if (!Ext.isEmpty(dlg.lookupReference('conditionFileUploadField').displayField.rawValue)) {
			BC.utils.ResourceUtils.insertDocument(form, successFn, function () {
				dlg.setLoading(false);
			});
		}
	},

	onClose: function () {
		var dlg = this.getView();

		dlg.hide();
	}
});