/**
 * Protocol Base Condition Option Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 13.09.2022
 */
Ext.define('PSAFS.view.protocol.condition.option.ProtocolBaseConditionOptionSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolBaseConditionOptionSubTabController',

	requires: [
		'BC.utils.NumberUtils',
		'Ext.util.Format',
		'PSAFS.view.protocol.condition.option.detail.ProtocolBaseConditionOptionDetailDialog'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		vm.getStore('gridStore').reload();
	},

	onBtnDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsProtocolBaseConditionOptionDetailDialog',
			viewModel: {
				data: {
					protocolBaseConditionOptionId: vm.get('selectedBaseConditionOptionRecord.protocolBaseConditionOptionId'),
				}
			},
		});
		// dlg.on('datachanged', me.onRefresh, me);
		dlg.show();
		dlg.on('datachanged', ()=>{me.onRefresh()});
	},

	/**
	 * @param {Number | null} value
	 * @param {Object} metadata
	 * @param {PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel} record
	 * @returns {string}
	 */
	discountRenderer: function (value, metadata, record) {
		if (value) {
			return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}
		return '';
	},
});