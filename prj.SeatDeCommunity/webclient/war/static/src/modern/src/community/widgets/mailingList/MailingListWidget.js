/**
 * TMailingListWidget
 *
 * @author ilja.meleskevic
 * @since 19/03/2024
 */
Ext.define('SDSC.community.widgets.mailingList.MailingListWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscMailingListWidget',

	requires: [
		'BC.Button',
		'BC.component.DialogWindow',
		'BC.field.TextField',
		'BC.form.FormPanel',
		'BC.grid.Grid',
		'Ext.data.validator.Email',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.admin.mail.MailingListItemOTOModel'
	],

	controller: /*  */ 'sdscMailingListWidgetController',
	viewModel: { type: 'sdscMailingListWidgetViewModel' },

	title: SDSC.i18n.text.E_MAIL_NOTIFICATIONS,

	listeners: {
		refresh: 'onRefresh'
	},

	getEmailAddressDialog: function () {

		if (!this.emailAddressDialog || this.emailAddressDialog.isDestroyed) {
			this.emailAddressDialog = this.add({
				xtype: 'bcDialogWindow',
				width: 400,
				title: SDSC.i18n.text.E_MAILADRESSE_ERFASSEN,
				items: [{
					xtype: 'bcFormPanel',
					buttons: [
						BC.Button.createButtonSave({
							formBind: true,
							ui: 'action round',
							margin: '0 10 0 0',
							handler: function (cmp) {
								this.lookupController().onEmailAddressSave(cmp);
							}
						}),
						BC.Button.createButtonCancel({
							ui: 'grey round',
							handler: function () {
								this.up('bcDialogWindow').destroy();
							}
						})
					],
					items: [
						{
							xtype: 'container',
							items: [
								{
									xtype: 'bcTextField',
									metadata: SDSC.modelGen.admin.mail.MailingListItemOTOModel.metadata.email,
									placeholder: SDSC.i18n.text.E_MAILADDRESSE,
									validators: [Ext.data.validator.Email.create()],
									hideLabel: true,
									required: true
								}
							]
						}
					]
				}
				],
				listeners: {
					show: 'onEmailDialogShow'
				}
			});
		}
		return this.emailAddressDialog;
	},

	items: [
		{
			xtype: 'container',
			cls: 'default-margin',
			layout: {
				type: 'vbox'
			},
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'hbox'
					},
					items: [
						{ flex: { grow: 1 } },
						{
							xtype: 'button',
							text: SDSC.i18n.text.NEUES_EMAIL_ERSTELLEN,
							bind: {
								permissionLevel: '{mailingListItemCreationPermissionLevel}'
							},
							ui: 'action round',
							handler: 'onMailingListItemCreate'
						}
					]
				},
			]
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'bcGrid',
			gridConfig: 'DEFAULT',
			ui: 'seasc-grid',
			plugins: {
				sdscPageSizeLoadingPlugin: true
			},
			bind: {
				store: '{mailingListStore}'
			},

			minHeight: 100,

			columns: function () {

				const m = SDSC.modelGen.admin.mail.MailingListItemOTOModel.metadata;
				return [
					{
						text: SDSC.i18n.text.E_MAIL,
						dataIndex: m.email.name,
						sortable: false,
						flex: { grow: 3 }
					},
					{
						width: 100,
						align: 'center',
						cell: {
							tools: [
								{
									type: 'edit',
									handler: 'onMailingListItemEdit',
									tooltip: SDSC.i18n.text.EDIT,
									permissionLevel: m.mailingListItemModificationPermissionLevel.name
								},
								{
									type: 'delete',
									handler: 'onMailingListItemDelete',
									tooltip: SDSC.i18n.text.DELETE,
									permissionLevel: m.mailingListItemDeletionPermissionLevel.name
								}]
						},
					},
				]
			}()
		}

	]

});