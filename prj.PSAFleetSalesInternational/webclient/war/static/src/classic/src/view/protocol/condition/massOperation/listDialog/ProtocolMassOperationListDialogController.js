/**
 * ProtocolMassOperationListDialogController
 *
 * @author bretislav.kindl
 * @since 23.06.2023
 */
Ext.define('PSAFS.view.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolMassOperationListDialogController',

	requires: [
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel'
	],

	uses: [
		'PSAFS.view.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog'
	],

	onRefresh: function () {
		const me = this,
			vm = this.getViewModel(),

			gridStore = vm.getStore('gridStore');
		if (!gridStore) {
			vm.notify();
			vm.getStore('gridStore').reload();
		}

	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.massoperation.ProtocolMassOperationBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel.metadata.viewProtocolOperationDescriptorListPermissionLevel.name, d.viewProtocolOperationDescriptorListPermissionLevel);
	},

	onClose: function () {
		this.getView().destroy();
	},

	/**
	 * @param {Ext.view.Table} component
	 * @param {HTMLElement} td
	 * @param {Number} cellIndex
	 * @param {Ext.data.Model} record
	 * @param {HTMLElement} tr
	 * @param {Number} rowIndex
	 * @param {Ext.event.Event} e
	 */
	onGridCellClick: function (component, td, cellIndex, record, tr, rowIndex, e) {
		const gridcolumn = component.ownerCt.getColumnManager().getHeaderAtIndex(cellIndex);
		const me = this;
		const m = PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel.metadata;

		if (gridcolumn.dataIndex === m.protocolMassOperationId.name) {
			/** @type {boolean} value */
			const value = record.get(gridcolumn.dataIndex);

			if (value) {
				const dialog = this.getProtocolMassOperationDescriptorListDialog();

				dialog.setProtocolMassOperationId(record.get(m.protocolMassOperationId.name));
				dialog.show();
			}
		}
	},

	getProtocolMassOperationDescriptorListDialog: function () {
		if (!this.__protocolMassOperationDescriptorListDialog) {
			this.__protocolMassOperationDescriptorListDialog = this.getView().add({ xtype: 'psafsProtocolMassOperationDescriptorListDialog' });
		}
		return this.__protocolMassOperationDescriptorListDialog;
	}

});