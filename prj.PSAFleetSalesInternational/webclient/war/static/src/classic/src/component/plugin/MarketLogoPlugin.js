/**
 * Market Logo Plugin
 *
 * @author priyanka.khatawate
 * @since 18-11-2020
 */
Ext.define('PSAFS.component.plugin.MarketLogoPlugin', {
	extend: 'PSAFS.component.plugin.AbstractLogoPlugin',
	alias: 'plugin.psafsMarketLogoPlugin',

	requires: [
		'BC.EnumMetadata',
		'PSAFS.modelGen.common.MarketContextAwareOTOModel'
	],

	config: {
		bindToRecordName: null
	},

	createLogoItems: function () {
		return [{
			margin: '0 0 10 0',
			height: 30,
			hidden: true,
			bind: {
				userCls: '{marketClsName}',
				hidden: '{marketLogoHidden}'
			}
		}]
	},

	init: function (boundlist) {
		const vm = boundlist.lookupController().getViewModel(),
			m = PSAFS.modelGen.common.MarketContextAwareOTOModel.metadata;

		vm.addFormula(
			'marketClsName',
			{
				bind: {
					marketCode: '{' + this.getBindToRecordName() + '.' + m.marketCode.name + '}'
				},
				get: function (val) {
					return 'psafs-flag-icon-' + val.marketCode + '-large';
				}
			});
		vm.addFormula(
			'marketLogoHidden',
			{
				bind: '{' + this.getBindToRecordName() + '.' + m.marketFieldPermissionLevel.name + '}',
				get: function (val) {
					return Ext.isEmpty(val) || val === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
				}
			});

		this.callParent(arguments);
	}
});