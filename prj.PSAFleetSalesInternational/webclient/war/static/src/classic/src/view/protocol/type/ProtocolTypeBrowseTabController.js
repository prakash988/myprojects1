/**
 * Protocol Type BrowseTab Controller
 *
 * @author Vivek.gn
 * @since 24-08-2020
 */
Ext.define('PSAFS.view.protocol.type.ProtocolTypeBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolTypeBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.type.ProtocolTypeBrowseViewOTOModel'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.type.ProtocolTypeBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.protocol.type.ProtocolTypeBrowseViewOTOModel.metadata.protocolTypeCreationPermissionLevel.name, d.protocolTypeCreationPermissionLevel);
		vm.set(PSAFS.modelGen.protocol.type.ProtocolTypeBrowseViewOTOModel.metadata.protocolTypeListExportPermissionLevel.name, d.protocolTypeListExportPermissionLevel);
	},

	onBtnDetail: function () {
		/** @type {PSAFS.modelGen.protocol.type.ProtocolTypeItemOTOModel} */
		const selectedRecord = this.getViewModel().get('selectedRecord');

		if (selectedRecord) {
			PSAFS.MainTabPanel.openProtocolTypeDetail(selectedRecord.getId());
		}
	},

	onNewProtocol: function () {
		PSAFS.MainTabPanel.openProtocolTypeDetail(null, BC.utils.BehaviorUtils.modes.create);
	}

});