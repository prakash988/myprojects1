/**
 * Customer Subsidiary Browse SubTab Controller
 *
 * @author petr.darbujan
 * @since 09.02.2022
 */
Ext.define('PSAFS.view.customer.subsidiary.CustomerSubsidiaryBrowseSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.psafsCustomerSubsidiaryBrowseSubTabController',

	requires: [
		'BC.utils.LinkUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.modelGen.customer.CustomerSubsidiaryItemOTOModel',
		'PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryBrowseViewOTOModel',
		'PSAFS.view.customer.subsidiary.ImportSubsidiariesDialog',
		'PSAFS.view.customer.subsidiary.SubsidiaryImportLogDialog'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'PSAFS.view.customer.subsidiary.detail.CustomerSubsidiaryDetailDialog'
	],

	onRefresh: function () {
		if (this.getViewModel().getStore('gridStore')) {
			this.getViewModel().getStore('gridStore').reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.customer.subsidiary.CustomerSubsidiaryBrowseViewOTO} */
			d = data.data;
		vm.set('createPermissionLevel', d.customerSubsidiaryCreationPermissionLevel);
		vm.set('exportPermissionLevel', d.customerSubsidiaryDataImportTemplateGenerationPermissionLevel);
		vm.set('importPermissionLevel', d.customerSubsidiaryDataImportingPermissionLevel);
		vm.set(PSAFS.modelGen.customer.subsidiary.CustomerSubsidiaryBrowseViewOTOModel.metadata.customerSubsidiaryListExportPermissionLevel.name, d.customerSubsidiaryListExportPermissionLevel);
	},

	onImportButton: function () {
		const me = this,
			v = me.getView();
		this.getViewModel().set('importDocumentId', null);
		let dlg = v.add({ xtype: 'psafsImportSubsidiariesDialog' });
		dlg.show();
	},

	onExportButton: function () {
		let me = this,
			vm = me.getViewModel();
		let params = {};
		params.customerId = vm.get('customerId');
		BC.utils.ResourceUtils.generateAndDownloadFile({
			tContext: vm.get('tContext'),
			requestConfig: {
				url: 'customerSubsidiary/readCustomerSubsidiaryDataImportTemplate.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			}
		}, true);
	},

	subsidiaryImportLogDialogOpen: function (data) {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsSubsidiaryImportLogDialog',
			viewModel: {
				data: {
					dialogData: data
				}
			},
		});
		dlg.show();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onNewSubsidiary: function (component, e) {
		const dialog = this.getView().add({ xtype: 'psafsCustomerSubsidiaryDetailDialog' });
		dialog.addListener('refresh',this.onRefresh, this);
		dialog.initDialog(null, BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onSubsidiaryDetail: function (component, e) {
		this.openCustomerSubsidiaryDetailDialog(this.getViewModel().get('selectedRecord').get('customerRelationId'));
	},

	openCustomerSubsidiaryDetailDialog: function (customerSubsidiaryId){
		const dialog = this.getView().add({ xtype: 'psafsCustomerSubsidiaryDetailDialog' });
		dialog.addListener('refresh',this.onRefresh, this);
		dialog.initDialog(customerSubsidiaryId, BC.utils.BehaviorUtils.modes.view);
	},

	onItemdblclick: function (component, record, item, index, e) {
		/* HPTASK simon.kohout 09.02.2022 22:54 temp will be replaced by detail dialog */
		const m = PSAFS.modelGen.customer.CustomerSubsidiaryItemOTOModel.metadata,
			selectedRecord = this.getViewModel().get('selectedRecord');

		if (selectedRecord) {
			// PSAFS.MainTabPanel.openCustomerDetailTab(selectedRecord.get(m.customerId.name));
			this.openCustomerSubsidiaryDetailDialog(selectedRecord.get(m.customerRelationId.name));
		}
	},

	customerCodeRenderer: function (value, metadata, record){
		const m = PSAFS.modelGen.customer.CustomerSubsidiaryItemOTOModel.metadata;
		return BC.utils.LinkUtils.generateLink(value, function () {
			PSAFS.MainTabPanel.openCustomerDetailTab(record.get(m.customerId.name));
		}, value);
	}

});