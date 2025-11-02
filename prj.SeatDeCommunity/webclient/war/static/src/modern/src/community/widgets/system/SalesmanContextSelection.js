/**
 *
 * @author adam.dressler
 * @since 08.01.2019
 */
Ext.define('SDSC.community.widgets.system.SalesmanContextSelection', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscSalesmanContextSelection',

	requires: [
		'BC.field.KeyValueCombo',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	controller: 'sdscSalesmanContextSelectionController',
	viewModel: { type: 'sdscSalesmanContextSelectionViewModel' },

	layout: 'vbox',

	bind: {
		layout: '{widgetLayout}',
		padding: '{widgetLayout === "vbox" ? "10 20 20 20" : 20}'
	},

	listeners: {
		refresh: 'onRefresh'
	},

	items: [
		{
			xtype: 'bcKeyValueCombo',
			queryParam: 'searchPattern',
			forceSelection: true,
			placeholder: SDSC.i18n.text.VERKAUFER_AUSWAHLEN,
			minChars: 2,
			bind: {
				store: '{salesmanStore}',
				selection: '{salesmanSelection}',
				margin: '{widgetLayout === "vbox" ? "0 10 0 10" : "0 10 0 0"}'
			},
			flex: 1,
			listeners: {
				change: 'onSalesmanSelection'
			}
		},
		{
			xtype: 'button',
			text: SDSC.i18n.text.AUSWAHL_ZURUCKSETZEN,
			ui: 'round small',
			handler: 'resetSalesman',
			bind: {
				margin: '{widgetLayout === "vbox" ? "15 10 0 10" : 0}'
			}
		}
	]
});
