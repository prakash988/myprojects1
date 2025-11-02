/**
 * SaleRegistrationForceValidationDialog
 *
 * @author ilja.meleskevic
 * @since 03/04/2024
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SaleRegistrationForceValidationDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscSaleRegistrationForceValidationDialog',

	requires: [
		'BC.Button',
		'BC.form.FormPanel',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	viewModel: { type: 'sdscSaleRegistrationForceValidationDialogViewModel' },
	controller: 'sdscSaleRegistrationForceValidationDialogController',

	modal: true,

	title:  SDSC.i18n.text.FAHRZEUG_WERTEN,

	width: 700,
	scrollable: 'y',

	listeners: {
		show: 'onShow'
	},

	bbar: [
		BC.Button.createButtonSave({
			text: SDSC.i18n.text.OK,
			formBind: true,
			ui: 'action round',
			margin: '0 10 0 0',
			handler: 'onSave',
			bind: {
				permissionLevel: '{saleRegistrationForceValidationDataModificationPermissionLevel}'
			}
		}),
		'->',
		BC.Button.createButtonCancel({
			ui: 'action round grey',
			handler: 'onCancel'
		})
	],
	items: [
		{
			xtype: 'bcFormPanel',
			maxHeight: 600,
			scrollable: 'y',

			items: [
				{
					html:  SDSC.i18n.text.BITTE_WAHLEN_SIE_FUR_WELCHEN_WETTBEWERB_SIE_DIESES_FAHRZEUG_WERTEN_UND_ALLE_WETTBEWERBSREGEN_DEAKTIVIEREN_MOCHTEN,
					cls: 'default-margin-lrb',
				},
				{
					xtype: 'container',
					maxHeight: 600,
					scrollable: 'y',
					reference: 'forceValidationItemsContainer',
					cls: 'default-margin-lrb',
					layout: {
						type: 'vbox'
					},
					items: []
				}
			]
		}
	]
});