/**
 * TocTextBlockPromoteAction Slave Tab Controller
 *
 * @author ilja.meleskevic
 * @since 10/10/2023
 */
Ext.define('SDBP.view.textBlock.detail.promoteAction.TextBlockPromoteActionSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdbpTextBlockPromoteActionSubTabController',

	requires: [
		'SDBP.modelGen.admin.planning.monetary.TocTextBlockPromoteActionBrowseViewOTOModel'
	],

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel();
		/** @type {SDBP.admin.planning.monetary.TocTextBlockPromoteActionBrowseViewOTO} */
		d = data.data;

		vm.set(
			SDBP.modelGen.admin.planning.monetary.TocTextBlockPromoteActionBrowseViewOTOModel.metadata.tocTextBlockPromoteActionExportListPermissionLevel.name,
			d.tocTextBlockPromoteActionExportListPermissionLevel
		);
	},
});