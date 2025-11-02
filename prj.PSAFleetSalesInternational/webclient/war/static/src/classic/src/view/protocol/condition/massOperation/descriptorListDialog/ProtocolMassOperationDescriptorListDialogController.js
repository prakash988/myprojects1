/**
 * ProtocolMassOperationDescriptorListDialogController
 *
 * @author bretislav.kindl
 * @since 23.06.2023
 */
Ext.define('PSAFS.view.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolMassOperationDescriptorListDialogController',

	requires: [
		'PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorItemOTOModel'
	],

	uses: [
		'BC.utils.LinkUtils'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel();
		vm.getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.massoperation.ProtocolOperationDescriptorBrowseViewOTO} */
			d = data.data;

		let dialogData = {
			createdAt: d.createdAt,
			createdByUserName: d.createdByUserName,
			operationStateChangedAt: d.operationStateChangedAt,
			operationStateChangedByUserName: d.operationStateChangedByUserName
		};
		vm.set('dialogData', dialogData);
	},

	onClose: function () {
		this.getView().hide();
	},

	/**
	 *
	 * @param {String} value - CustomerName or National ID
	 * @param metadata
	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel} record
	 */
	customerRenderer: function (value, metadata, record) {
		if (record.get(PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorItemOTOModel.metadata.customerId.name)) {
			return BC.utils.LinkUtils.generateLink(
				value,
				function () {
					PSAFS.MainTabPanel.openCustomerDetailTab(record.get(PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorItemOTOModel.metadata.customerId.name));
				},
				value);
		} else {
			return value;
		}
	},

	/**
	 *
	 * @param {String} value - CustomerName or National ID
	 * @param metadata
	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel} record
	 */
	protocolRenderer: function (value, metadata, record) {
		if (record.get(PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorItemOTOModel.metadata.protocolId.name)) {
			return BC.utils.LinkUtils.generateLink(
				value,
				function () {
					PSAFS.MainTabPanel.openProtocolDetailTab(record.get(PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorItemOTOModel.metadata.protocolId.name));
				},
				value);
		} else {
			return value;
		}
	}
});