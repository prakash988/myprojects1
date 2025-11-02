/**
 *
 * @author adam.dressler
 * @since 18.01.2019
 */
Ext.define('SDSC.community.widgets.member.tocUserAgreement.TocUserAgreementWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscTocUserAgreementWidget',

	requires: [
		'BC.field.DisplayField',
		'BC.field.KeyValueCombo',
		'Ext.field.Checkbox',
		'Ext.field.Email',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	height: 260,

	widgetType: SDSC.EnumMetadata.view.WidgetType.constants.TOC_USER_AGREEMENT.name,

	// title: SDSC.i18n.text.TOC_USER_AGREEMENT,

	controller: 'sdscTocUserAgreementWidgetController',
	viewModel: { type: 'sdscTocUserAgreementWidgetViewModel' },

	listeners: {
		refresh: 'onRefresh'
	},

	padding: 10,

	layout: 'vbox',

	items: [
		{
			xtype: 'container',
			flex: { grow: 1 },
			layout: {
				type: 'hbox',
				align: 'center',
				pack: 'center'
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'vbox'
					},
					items: [
						{
							xtype: 'bcDisplayField',
							cls: 'padding-right-5',
							label: SDSC.i18n.text.MEINE_NAME_,
							labelWidth: 220,
							flex: { grow: 1 },
							labelTextAlign: 'right',
							bind: {
								value: '{userAgreement.displayName}'
							}
						},
						{
							xtype: 'bcDisplayField',
							cls: 'padding-right-5',
							margin: 0,
							label: SDSC.i18n.text.MEINE_SEAT_VERKAUFER_NR_,
							labelWidth: 220,
							labelTextAlign: 'right',
							hidden: true,
							bind: {
								value: '{userAgreement.seatSalesmanNumber}',
								hidden: '{!salesmanNumberBehavior.visible}'
							}
						},
						{
							xtype: 'emailfield',
							label: SDSC.i18n.text.EMAIL_,
							cls: 'padding-right-5',
							labelAlign: 'left',
							labelTextAlign: 'right',
							labelWidth: 220,
							width: 440,
							bind: {
								value: '{userAgreement.saleCompetitionEmail}'
							},
							listeners: {
								change: function(cmp, newVal){
									var re = /^(([^<>()\[\]\\.,;:\s@"]+(\.[^<>()\[\]\\.,;:\s@"]+)*)|(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/,
										isEmailValid = re.test(String(newVal).toLowerCase());

									cmp.setError('');
									if (!isEmailValid){
										cmp.setError('Dieses Feld sollte eine E-Mail-Adresse enthalten. Format: "user@example.com');
									}

									this.lookupViewModel().set('isEmailValid', isEmailValid);
								}
							}
						},
						{
							xtype: 'bcKeyValueCombo',
							label: SDSC.i18n.text.ICH_NEHME_TEIL_AM_WETTBEWERB_FUR_,
							cls: 'padding-right-5',
							labelAlign: 'left',
							labelWidth: 220,
							width: 440,
							labelTextAlign: 'right',
							queryMode: 'local',
							forceSelection: true,
							hidden: true,
							bind: {
								store: '{salesmanTypeStore}',
								value: '{userAgreement.salesmanType.id}',
								hidden: '{!salesmanTypeModificationBehavior.visible}'
							}
						}
					]
				}
			]
		},
		{
			xtype: 'container',
			layout: 'vbox',
			items: [
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						{
							xtype: 'checkbox',
							boxLabel: SDSC.i18n.text.ICH_AKZEPTIERE_DIE_AKTIONSBEDINGUNGEN_DIESES_VERKAUFSWETTBEWERBS_UND_ERKLARE_HIERMIT_MEINE_TEILNAHME_,
							bind: {
								boxLabel: '{acceptBoxLabel}',
								checked: '{userAgreement.tocAccepted}'
							}
						},
						{
							flex: { grow: 1 }
						}
					]
				},
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						{
							xtype: 'button',
							text: SDSC.i18n.text.AUS_SEAT_VERKAUFERCLUB_AUSTRETEN,
							ui: 'action round',
							handler: 'onRejectAgreement',
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{!tocRejectionBehavior.visible}',
								disabled: '{tocRejectionBehavior.disabled}'
							}
						},
						{
							flex: { grow: 1 }
						},
						{
							xtype: 'button',
							text: SDSC.i18n.text.TEILNAHME_BESTATIGEN___A.slice(0, -3),
							ui: 'action round',
							handler: 'onAcceptTermOfConditions',
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{!tocAcceptancePermissionBehavior.visible}',
								disabled: '{tocAcceptancePermissionBehavior.disabled || !userAgreement.tocAccepted || !isEmailValid}'
							}
						},
						{
							xtype: 'button',
							text: SDSC.i18n.text.TEILNAHME_BESTATIGEN___S.slice(0, -3),
							ui: 'action round',
							handler: 'onRegisterSalesman',
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{!salesmanRegistrationBehavior.visible}',
								disabled: '{salesmanRegistrationBehavior.disabled || !userAgreement.tocAccepted || !isEmailValid || !userAgreement.salesmanType.id}'
							}
						}
					]
				}
			]
		}
	]
});