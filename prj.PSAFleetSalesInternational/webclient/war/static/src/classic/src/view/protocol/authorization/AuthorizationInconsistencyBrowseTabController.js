/**
 * Authorization Inconsistency Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 04.11.2021
 */
Ext.define('PSAFS.view.protocol.authorization.AuthorizationInconsistencyBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsAuthorizationInconsistencyBrowseTabController',

	requires: [
		'BC.utils.LinkUtils',
		'PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationInconsistencyBrowseViewOTOModel'
	],

	uses: [
		'BC.utils.NumberUtils',
		'Ext.util.Format'
	],

	onRefresh: function () {
		const store = this.getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.authorization.ProtocolAuthorizationInconsistencyBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.protocol.authorization.ProtocolAuthorizationInconsistencyBrowseViewOTOModel.metadata.protocolAuthorizationInconsistencyListExportPermissionLevel.name, d.protocolAuthorizationInconsistencyListExportPermissionLevel);
	},

	onCarModelCodeRender: function (value, metaData, record) {
		if (value) {
			return BC.utils.LinkUtils.generateLink(value, function () {
				PSAFS.MainTabPanel.openCarModelDetailTab(record.get('carModelId'))
			});
		}
	},

	onDiscountByProtocolAuthorizationRender: function (value, metaData, record) {
		return (value)
			? BC.utils.LinkUtils.generateLink(
				Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT),
				function () {
					PSAFS.MainTabPanel.openAuthorizationBrowseTab(PSAFS.EnumMetadata.protocol.ProtocolAuthorizationType.constants.DISCOUNT.name, record.get('protocolAuthorizationId'), record.get('protocolAuthorizationRestrictionId'));
				})
			: '';
	}

});