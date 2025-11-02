/**
 * override of BC.view.panel.Tab with implemantation of UI changing based on user or mandant context
 *
 * @author adam.dressler
 * @since 08.01.2018
 */
Ext.define('PSAFS.overrides.Tab', {
	override: 'BC.view.panel.Tab',

	requires: [
		'PSAFS.component.Button'
	],

	initComponent: function () {
		this.callParent(arguments);

		this.addCls('psafs-mainTab');
	},

	config: {
		defaultButtons: [
			PSAFS.component.Button.createButtonRefresh({ handler: 'onRefreshButtonClick'}),
			PSAFS.component.Button.createButtonClose({ handler: 'onClose'})
		]
	}
});