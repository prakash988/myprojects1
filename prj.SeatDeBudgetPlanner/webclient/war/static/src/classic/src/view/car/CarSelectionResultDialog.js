/**
 *
 * @author adam.dressler
 * @since 28.05.2019
 */
Ext.define('SDBP.view.car.CarSelectionResultDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdbpCarSelectionResultDialog',

	requires: [
		'BC.i18n',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDBP.i18n'
	],

	title: BC.i18n.text.common.dlg.info.TITLE,

	closable: true,

	cls: 'car-selection-upload-result',

	width: 500,
	layout: 'vbox',

	bbar: [
		'->',
		{
			xtype: 'button',
			text: BC.i18n.text.common.btn.ok.LABEL,
			cls: 'car-selection-upload-button-ok',
			width: 70,
			handler: function () {
				this.up('bcDialogWindow').hide();
			}
		},
		'->'
	],

	items: [
		{
			xtype: 'container',
			layout: 'hbox',
			margin: 10,
			height: 40,
			items: [
				{
					xtype: 'container',
					height: 40,
					cls: 'car-selection-icon x-message-box-icon x-dlg-icon x-message-box-info '
				},
				{
					xtype: 'container',
					margin: '7 0 0 32',
					bind: {
						html: '{markedCarsText}'
					}
				}]
		},
		{
			xtype: 'container',
			margin: '10 10 0 10',
			hidden: true,
			bind: {
				hidden: '{!notFoundCarText}',
				html: SDBP.i18n.text.view.car.CarSelectionDialog.CARS_NOT_FOUND
			}
		},
		{
			xtype: 'container',
			margin: '5 10 10 20',
			maxHeight: 300,
			width: '100%',
			scrollable: 'y',
			hidden: true,
			bind: {
				hidden: '{!notFoundCarText}',
				html: '{notFoundCarText}'
			}
		}
	]
});