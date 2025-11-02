/**
 * Market Logo Plugin
 *
 * @author priyanka.khatawate
 * @since 18-11-2020
 */
Ext.define('PSAFS.component.plugin.OriginTypeLogoPlugin', {
	extend: 'PSAFS.component.plugin.AbstractLogoPlugin',
	alias: 'plugin.psafsOriginTypeLogoPlugin',

	requires: [
		'BC.utils.RecordUtils',
		'Ext.container.Container',
		'Ext.layout.container.VBox',
		'PSAFS.IconClassMap',
		'PSAFS.modelGen.common.DataOriginTypeAwareOTOModel'
	],

	config: {
		bindToRecordName: null
	},

	createLogoItems: function () {
		return [{
			xtype: 'component',
			margin: '0 0 0 0',
			padding: '0 13 0 10',
			height: 30,
			style: {
				fontSize: '23px'
			},
			bind: {
				html: '{originTypeClsName}',
				//hidden: '{marketLogoHidden}'
			}
		}]
	},

	init: function (boundlist) {
		const vm = boundlist.lookupController().getViewModel(),
			m = PSAFS.modelGen.common.DataOriginTypeAwareOTOModel.metadata,
			c = PSAFS.EnumMetadata.system.DataOriginType.constants;

		vm.addFormula(
			'originTypeClsName',
			{
				bind: '{' + this.getBindToRecordName() + '.' + m.originType.name + '}',
				get: function (val) {
					const originType = BC.utils.RecordUtils.idOf(val),
						iconMap = PSAFS.IconClassMap.BCnDataOriginType;

					let iconData = iconMap.items[originType] ? iconMap.items[originType] : null;
					if (!iconData) {
						return;
					}

					return '<i class="' + iconData.iconClass + '" data-qtip="' + iconData.tooltip + '" ></i>';

				}
			});


		this.callParent(arguments);
	}
});