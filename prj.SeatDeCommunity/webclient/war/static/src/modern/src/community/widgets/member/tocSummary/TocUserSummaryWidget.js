/**
 *
 * @author adam.dressler
 * @since 18.01.2019
 */
Ext.define('SDSC.community.widgets.member.tocSummary.TocUserSummaryWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscTocUserSummaryWidget',

	requires: [
		'BC.Button',
		'BC.field.DisplayField',
		'Ext.field.Checkbox',
		'Ext.field.Email',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	widgetType: SDSC.EnumMetadata.view.WidgetType.constants.TOC_USER_SUMMARY.name,

	controller: 'sdscTocUserSummaryWidgetController',
	viewModel: { type: 'sdscTocUserSummaryWidgetViewModel' },

	listeners: {
		refresh: 'onRefresh'
	},

	cls: 'default-padding',

	style: {
		'position': 'fixed;',
		'top': '0px'
	},

	items: [
		{
			xtype: 'container',
			height: 150,
			layout: {
				type: 'hbox',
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
							label: SDSC.i18n.text.TEILNAHME_AM_WETTBEWERB_FUR_,
							cls: Ext.isIE ? 'ie-11-bold-fix' : '',
							labelWidth: 220,
							labelTextAlign: 'right',
							hidden: true,
							bind: {
								value: '{userSummary.salesmanType.text}',
								hidden: '{!salesmanTypeBehavior.visible}'
							}
						},
						{
							xtype: 'bcDisplayField',
							cls: 'padding-right-5',
							label: SDSC.i18n.text.MEINE_NAME_,
							labelWidth: 220,
							labelTextAlign: 'right',
							bind: {
								value: '{userSummary.displayName}'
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
								value: '{userSummary.seatSalesmanNumber}',
								hidden: '{!salesmanNumberBehavior.visible}'
							}
						},
						{
							xtype: 'container',
							layout: 'hbox',
							items: [
								{
									xtype: 'bcDisplayField',
									label: SDSC.i18n.text.EMAIL_,
									labelWidth: 220,
									labelTextAlign: 'right',
									cls: 'padding-right-5',
									hidden: true,
									bind: {
										value: '{userSummary.saleCompetitionEmail}',
										hidden: '{emailEditing}'
									}
								},
								{
									xtype: 'emailfield',
									placeholder: SDSC.i18n.text.EMAIL_,
									cls: 'highlight-enabled',
									width: 300,
									hidden: true,
									bind: {
										value: '{userSummary.saleCompetitionEmail}',
										hidden: '{!emailEditing}'
									},
									listeners: {
										change: function (cmp, newVal) {
											var re = /^(([^<>()\[\]\\.,;:\s@"]+(\.[^<>()\[\]\\.,;:\s@"]+)*)|(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/,
												isEmailValid = re.test(String(newVal).toLowerCase());

											cmp.setError('');
											if (!isEmailValid) {
												cmp.setError('Dieses Feld sollte eine E-Mail-Adresse enthalten. Format: "user@example.com');
											}

											this.lookupViewModel().set('isEmailValid', isEmailValid);
										}
									}
								},
								BC.Button.createButtonEdit({
									text: '',
									ui: 'noborder',
									cls: 'default-button-margin-left',
									handler: 'onEmailEdit',
									hidden: true,
									disabled: true,
									bind: {
										hidden: '{!emailModificationBehavior.visible || emailEditing}',
										disabled: '{emailModificationBehavior.disabled}'
									}
								}),
								BC.Button.createButtonSave({
									text: '',
									ui: 'action round',
									cls: 'default-button-margin-left',
									handler: 'onEmailSave',
									hidden: true,
									disabled: true,
									bind: {
										hidden: '{!emailEditing}',
										disabled: '{!isEmailValid}'
									}
								}),
								BC.Button.createButtonCancel({
									text: '',
									ui: 'grey round',
									cls: 'default-button-margin-left',
									handler: 'onEmailEditCancel',
									hidden: true,
									bind: {
										hidden: '{!emailEditing}'
									}
								})
							]
						}
					]
				}
			]
		},
		{
			xtype: 'container',
			layout: 'vbox',
			minHeight: 50,
			style: {
				'position': 'fixed;',
				'bottom': '0px'
			},
			items: [
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						{
							xtype: 'checkbox',
							disabled: true,
							hidden: true,
							bind: {
								boxLabel: '{acceptBoxLabel}',
								checked: '{userSummary.tocAccepted}',
								hidden: '{!salesmanNumberBehavior.visible}'
							}
						}
					]
				},
				{
					xtype: 'container',
					minHeight: 50,
					items: [
						{
							xtype: 'button',
							text: SDSC.i18n.text.AUS_SEAT_VERKAUFERCLUB_AUSTRETEN,
							ui: 'action round large',
							handler: 'onRejectAgreement'
						},
						{
							flex: { grow: 1 }
						}
					]
				}
			]
		}
	]
});