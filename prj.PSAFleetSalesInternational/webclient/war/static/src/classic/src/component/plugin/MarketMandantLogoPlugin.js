/**
 * Market Mandant Logo Plugin
 *
 * @author Vivek.gn
 * @since 29-09-2020
 */
Ext.define('PSAFS.component.plugin.MarketMandantLogoPlugin', {
	extend: 'PSAFS.component.plugin.MarketLogoPlugin',
	alias: 'plugin.psafsMarketMandantLogoPlugin',

	requires: [
		'BC.EnumMetadata',
		'PSAFS.modelGen.common.MarketMandantContextAwareOTOModel'
	],

	config: {
		bindToRecordName: null
	},


	createLogoItems: function () {
		const items = this.callParent(arguments);
		items.push({
			margin: '0 0 10 0',
			height: 35,
			bind: {
				userCls: '{mandantClsName}'
			}
		});
		return items;
	},

	init: function (boundlist) {
		const vm = boundlist.lookupController().getViewModel(),
			m = PSAFS.modelGen.common.MarketMandantContextAwareOTOModel.metadata;

		vm.addFormula(
			'mandantClsName',
			{
				bind: {
					mandantCode: '{' + this.getBindToRecordName() + '.' + m.mandantCode.name + '}',
					mandantFieldPermissionLevel: '{' + this.getBindToRecordName() + '.' + m.mandantFieldPermissionLevel.name + '}}'
				},
				get: function (val) {
					return (Ext.isEmpty(val.mandantFieldPermissionLevel) || val.mandantFieldPermissionLevel === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name)
						? ''
						: 'psafs-logo-icon-' + val.mandantCode;
				}
			});


		this.callParent(arguments);
	}
});