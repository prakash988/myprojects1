/**
 * Volume plan detail validation result dialog
 */
Ext.define('SDBP.view.planning.volume.potential.PotentialVolumePlanValidationResultDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdbpPotentialVolumePlanValidationResultDialog',

	requires: [
		'BC.component.Button',
		'BC.i18n',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill'
	],

	title: BC.i18n.text.common.dlg.warning.TITLE,

	closable: false,
	modal: true,

	width: 500,
	layout: 'vbox',
	//bodyStyle: 'background-color: #F1F1F1;',

	buttons: [
		'->',
		BC.component.Button.createButtonOk({
			hidden: true,
			bind: {
				hidden: '{!validationStatusChange}'
			},
			handler: 'onPotentialVolumePlanValidationResultDialogOk'
		}),
		BC.component.Button.createButtonClose({
			hidden: true,
			bind: {
				hidden: '{validationStatusChange}'
			},
			handler: function () {
				this.up('sdbpPotentialVolumePlanValidationResultDialog').hide();
			}
		}),
		BC.component.Button.createButtonCancel({
			hidden: true,
			bind: {
				hidden: '{!validationStatusChange}'
			},
			handler: function () {
				this.up('sdbpPotentialVolumePlanValidationResultDialog').hide();
			}
		}),
		'->'
	],

	items: [
		{
			xtype: 'box',
			margin: '10 10 10 10',
			hidden: true,
			bind: {
				hidden: '{!validationOverlappingCarsText}',
				html: '{validationOverlappingCarsText}'
			}
		},
		{
			xtype: 'box',
			margin: '0 10 10 10',
			hidden: true,
			bind: {
				hidden: '{!validationNotFittingCarsText}',
				html: '{validationNotFittingCarsText}'
			}
		},
		{
			xtype: 'box',
			margin: '0 10 10 10',
			hidden: true,
			bind: {
				hidden: '{!validationStatusChange}',
				html: '{validationStatusChangeText}'
			}
		},
	]
});
