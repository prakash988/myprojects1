/**
 * ItemSelectorDialog
 *
 * @author Sreeraj Rajappan
 * @since 22-02-2018
 */
Ext.define('PSAFS.view.common.ZipSelectorDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsZipSelectorDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.NumberField',
		'BC.i18n',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	width: 500,
	height: 190,
	modal: true,
	validateOnShow: true,
	modeHolder: true,
	bind: {
		mode: '{zipSelectorDialogDialogMode}'
	},

	title: BC.i18n.text.common.dlg.choose.TITLE,

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonOk({
				handler: 'onSaveZipDialog',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCloseZipDialog'
			})
		],
		defaults: {
			xtype: 'bcNumberField'
		},
		items: [
			{
				fieldLabel: PSAFS.i18n.text.common.field.label.ZIP,
				width: 260,
				bind: {
					value: '{zipCodeEquals}'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.customer.selection.field.label.ZIPBEGINSWITH,
				width: 260,
				bind: {
					value: '{zipCodeBeginsWith}'
				}
			},
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'bcNumberField'
				},
				items: [
					{
						fieldLabel: PSAFS.i18n.text.customer.selection.field.label.ZIPBETWEEN,
						width: 260,
						bind: {
							value: '{zipCodeStart}'
						}
					},
					{
						margin: '0 0 0 10',
						fieldLabel: PSAFS.i18n.text.common.text.AND,
						width: 200,
						labelWidth: 50,
						bind: {
							value: '{zipCodeEnd}'
						}
					}
				]
			}
		]
	}
});