/**
 * Protocol Base Condition Browse Tab Controller
 *
 * @author Vivek.gn
 * @since 26-08-2020
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBaseConditionBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolBaseConditionBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBrowseViewOTOModel'
	],

	uses: [
		'BC.utils.RecordUtils'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.condition.ProtocolBaseConditionBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBrowseViewOTOModel.metadata.protocolBaseConditionListExportPermissionLevel.name,
			d.protocolBaseConditionListExportPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.condition.ProtocolBaseConditionBrowseViewOTOModel.metadata.protocolBaseConditionCreationPermissionLevel.name,
			d.protocolBaseConditionCreationPermissionLevel
		);
	},

	onProtocolBaseConditionDetailClick: function () {
		PSAFS.MainTabPanel.openProtocolBaseCondition(BC.utils.RecordUtils.idOf(this.getViewModel().get('selectedBaseConditionRecord')));
	},

	onProtocolBaseConditionCreate: function () {
		PSAFS.MainTabPanel.openProtocolBaseCondition(null, BC.utils.BehaviorUtils.modes.create);
	}
});