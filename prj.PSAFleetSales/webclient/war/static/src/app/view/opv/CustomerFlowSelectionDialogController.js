/**
 * @author adam.dressler
 * @since 03.04.2018
 */
Ext.define('PSAFS.view.opv.CustomerFlowSelectionDialogController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerFlowSelectionDialogController',

	requires: [
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDetailOTOModel',
		'PSAFS.modelGen.customer.CustomerKeyValueOTOModel'
	],

	onChange: function (radioButton, value) {
		this.getViewModel().set('showCombo', !value);
	},

	onOk: function (btn) {
		var dlg = btn.up('psafsCustomerFlowSelectionDialog'),
			dialogData = this.getViewModel().get('customerFlowRecord') || {},
			workflowData = this.workflowData || {};



		if (dialogData.contactTargetName && dialogData.contactTargetName.id === 'LINKEDPSACUSTOMER') {

			if(!this.getView().getForm().isValid()){
				return;
			}

			var OTO = PSAFS.modelGen.customer.CustomerKeyValueOTOModel.metadata;

			var customerId = Ext.isObject(dialogData.customerWhispererName) ? dialogData.customerWhispererName[OTO.id.name] : dialogData.whispererValue;

			dlg.setLoading(true);

			BC.utils.RequestUtils.ajax({
				url: 'system/linkOpvCustomer.json',
				params: {
					customerId: customerId,
					opvCustomerIdent: this.getView().workflowData.externalData.opvCustomerIdent,
					userContext: BC.userContext
				},
				context: {
					mandantContext: BC.userContext
				}
			}).then(function (result) {
				if (result.success) {
					dlg.setLoading(false);
					dlg.hide();

					PSAFS.MainTabPanel.openTab({
						xtype: dlg.getCustomerDetailTabConfig().xtype,
						viewModel: {
							data: {
								customerId: customerId,
								mandantContext: mandantContext,
								defaultActiveTabPermissionName: PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerContractDataPermissionLevel.name
							}
						}
					});
				}
			}).done();
		}

		// CUSTOMERDETAIL
		// else if (Ext.getCmp('customerDetail' + idSuffix).getValue()) {
		else if (dialogData.contactTargetName && dialogData.contactTargetName.id === 'CUSTOMERDETAIL') {

			dlg.setLoading(true);

			var customerId,
				customerPersonId,
				mandantContext,
				startTab = 'psafsCustomerDetailTab',
				defaultActiveTabPermissionName;

			var businessCustomerNumber = this.workflowData && this.workflowData.businessCustomerNumber;
			if (!Ext.isEmpty(businessCustomerNumber)) {
				defaultActiveTabPermissionName = PSAFS.JsonEnum.customer.CustomerWorkflowCode.constants.CUSTOMER_CONTRACT.name
			}

			// Ext.Function.defer(BC.util.LinkManagement.openMasterPanel, 100, this, [startTab, null, true, initParams]);

			PSAFS.MainTabPanel.openTab({
				xtype: startTab,
				viewModel: {
					data: {
						customerId: customerId,
						customerPersonId: customerPersonId,
						defaultActiveTabPermissionName: defaultActiveTabPermissionName,
						contactPersonDlgOnShow: true,
						mandantContext: mandantContext
					}
				}
			});
			dlg.hide();
		} else {
			dlg.setLoading(true);
			var startTab = {
				xtype: 'psafsCustomerBrowseTab',
				viewModel: {
					data: {
						opvData: dlg.opvData,
						workflowData: dlg.workflowData,
						gridConfig: 'DEFAULT'
					}
				}
			};

			var externalSystemParams = {};

			externalSystemParams.customerName = workflowData.opvCustomerName;
			externalSystemParams.street = workflowData.opvStreet;
			externalSystemParams.streetNumber = workflowData.opvStreetNumber;
			externalSystemParams.city = workflowData.opvCity;
			externalSystemParams.zip = workflowData.opvZip;
			externalSystemParams.externalCustomerIdent = workflowData.opvCustomerIdent;
			externalSystemParams.externalSystemId = workflowData.opvExternalSystemId;

			var initParams = {
				externalSystemParams: externalSystemParams,
				customerWorkflowCode: PSAFS.EnumMetadata.customer.CustomerWorkflowCode.constants.CUSTOMER_DIALOG_CREATION.name
			};

			Ext.Function.defer(PSAFS.view.main.MainTabPanel.openTab, 100, PSAFS.view.main.MainTabPanel, [startTab]);
			dlg.setLoading(false);
			dlg.hide();
		}
	},

	onCustomerFlowSelectionDialogShow: function () {
		var vm = this.getViewModel();

		if (this.getView().workflowData) {
			vm.set('openCustomerDetailLabel', Ext.String.format(PSAFS.i18n.text.customer.field.label.CUSTOMERDETAIL, this.getView().workflowData.externalData.businessCustomerNumber, this.getView().workflowData.externalData.customerName));
			vm.set('customerDetailHidden', !this.getView().opvData.customerViewing);
			vm.set('customerFlowRecord', {
				contactTargetName: {
					id: "LINKEDPSACUSTOMER"
				}
			})
		}
	}
});