/**
 * Member detail view.
 *
 * @author jan.milota
 * @since 24.11.2016
 */
Ext.define('SDSC.view.community.member.MemberDetail', {
	extend: 'Ext.Container',
	alias: 'widget.sdscMemberDetail',

	requires: [
		'BC.component.Button',
		'BC.component.DialogWindow',
		'BC.component.ImageCropBox',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextArea',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.field.FileButton',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDSC.component.common.Widget',
		'SDSC.component.community.activity.ActivityListWidget',
		'SDSC.component.community.member.MemberImageBox',
		'SDSC.component.community.member.MemberTableWidget',
		'SDSC.i18n',
		'SDSC.modelGen.community.member.MemberDetailOTOModel',
		'SDSC.view.community.member.MemberDetailController',
		'SDSC.view.community.member.MemberDetailViewModel'
	],

	controller: 'sdscMemberDetailController',
	viewModel: {
		type: 'sdscMemberDetailViewModel'
	},

	isTab: true,  // to be selected by query to identify container where  dialogs will be places (to be centered here, used by e.g. ImageUploadPlugin)

	listeners: {
		activate: 'onRefresh'
	},

	padding: 10,


	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	lazyItems: [
		{
			xtype: 'bcDialogWindow',
			lazyConfigName: 'cropDialog',
			title: SDSC.i18n.text.KEY65,
			modal: true,
			constrain: true,
			minWidth: 320,
			listeners: {
				show: 'onCropDialogShow'
			},
			items: [
				{
					xtype: 'bcImageCropBox',
					squareCrop: true,
					bind: {
						file: '{imageFile}',
						cropData: '{imageCropData}'
					}
				}
			],
			buttons: [
				'->',
				BC.component.Button.createButtonSave({
					handler: 'onImageCropOk',
					text: SDSC.i18n.text.KEY70,
					disabled: true,
					bind: {
						disabled: '{!imageCropData}'
					}
				})
			]
		}
	],

	items: [
		{
			xtype: 'sdscMemberTableWidget',
			flex: 1,
			scrollable: true,
			title: SDSC.i18n.text.KEY43,
			hidden: true,
			imageSize: 80,
			listeners: {
				refresh: 'onContactListRefresh',
				contactAccepted: 'onContactAccepted',
				contactRefused: 'onContactRefused'
			},
			bind: {
				store: '{contactListStore}',
				hidden: '{contactTableWidgetHidden}'
			}
		},
		{
			xtype: 'sdscWidget',
			title: SDSC.i18n.text.KEY45,
			scrollable: true,
			flex: 1,
			margin: '0 0 0 10',
			hidden: true,
			listeners: {
				refresh: 'onMemberDetailRefresh'
			},
			bind: {
				hidden: '{memberDetailHidden}'
			},
			layout: {
				type: 'vbox',
				align: 'center'
			},
			items: [{
				xtype: 'container',
				margin: '15 0 0 0',
				layout: {
					type: 'hbox',
					align: 'top'
				},
				items: [
					{
						xtype: 'sdscMemberImageBox',
						listeners: {
							imageReady: 'onImageCrop'
						},
						setEditHidden: function (val) {
							this.setMargin(val ? 0 : '0 0 0 35');
						},
						bind: {
							memberImageId: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberImageId.name + '}',
							imageFile: '{imageFile}',
							cropData: '{imageCropData}',
							allowImageDrop: '{!memberImageEditButtonBehavior.disabled}',
							editHidden: '{memberImageEditHidden}'
						}
					},
					{
						xtype: 'container',
						layout: 'vbox',
						items: [{
							xtype: 'filebutton',
							margin: '5 0 0 24',
							ui: 'small',
							iconCls: 'icon-button-edit',
							publishes: 'file',
							setFile: function (file) {
								if (!file) {
									this.reset();
								}
							},
							listeners: {
								change: function () {
									if (this.fileInputEl) {
										this.publishState('file', this.fileInputEl.dom.files[0]);
									}
								}
							},
							hidden: true,
							disabled: true,
							bind: {
								file: '{imageFile}',
								hidden: '{!memberImageEditButtonBehavior.visible}',
								disabled: '{memberImageEditButtonBehavior.disabled}'
							}
						},
							BC.component.Button.createButtonSave({
								xtype: 'button',
								margin: '0 0 0 2',
								text: '',
								handler: 'onImageSave',
								hidden: true,
								bind: {
									hidden: '{!imageCropData}'
								}
							}),
							BC.component.Button.createButtonCancel({
								xtype: 'button',
								margin: '2 0 0 2',
								text: '',
								handler: 'onImageModifyCancel',
								hidden: true,
								bind: {
									hidden: '{!imageCropData}'
								}
							})
						]
					}
				]
			},
				{
					xtype: 'box',
					margin: '15 0 0 0',
					style: {
						fontWeight: 'bold',
						fontSize: '1.5em'
					},
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.displayName.name + '}'
					}
				},
				{
					xtype: 'box',
					margin: '30 0 0 0',
					style: { fontWeight: 'bold' },
					hidden: true,
					bind: {
						html: SDSC.i18n.text.KEY38,
						hidden: '{!memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerName.name + '}'
					}
				},
				{
					xtype: 'box',
					margin: '5 0 0 0',
					hidden: true,
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerName.name + '}',
						hidden: '{!memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerName.name + '}'
					}
				},
				{
					xtype: 'box',
					margin: '3 0 0 0',
					hidden: true,
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerStreet.name + '}',
						hidden: '{!memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerStreet.name + '}'
					}
				},
				{
					xtype: 'box',
					margin: '3 0 0 0',
					hidden: true,
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerZipAndCity.name + '}',
						hidden: '{!memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerZipAndCity.name + '}'
					}
				},
				{
					xtype: 'container',
					margin: '30 0 0 0',
					layout: {
						type: 'hbox',
						align: 'middle'
					},
					items: [
						{
							xtype: 'box',
							margin: '0 0 0 10',
							style: { fontWeight: 'bold' },
							html: SDSC.i18n.text.KEY44
						},
						BC.component.Button.createButtonEdit({
							text: '',
							ui: 'small',
							margin: '2 0 10 20',
							handler: 'onHobbiesEdit',
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{!memberHobbiesEditButtonBehavior.visible}',
								disabled: '{memberHobbiesEditButtonBehavior.disabled}'
							}
						}),
						BC.component.Button.createButtonSave({
							text: '',
							margin: '0 0 0 15',
							handler: 'onHobbiesEditSave',
							hidden: true,
							bind: {
								hidden: '{!hobbiesEditing}',
								disabled: '{!hobbiesEditor.valid}'
							}
						}),
						BC.component.Button.createButtonCancel({
							text: '',
							margin: '0 0 0 2',
							handler: 'onHobbiesEditCancel',
							hidden: true,
							bind: {
								hidden: '{!hobbiesEditing}'
							}
						})
					]
				},
				{
					xtype: 'box',
					margin: '0 10 0 10',
					flex: 1,
					hidden: false,
					style: {
						whiteSpace: 'pre'
					},
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.hobbyDescription.name + ':htmlEncode}',
						hidden: '{hobbiesEditing}'
					}
				},
				{
					xtype: 'bcTextArea',
					reference: 'hobbiesEditor',
					margin: '0 10 0 10',
					flex: 1,
					width: '100%',
					minHeight: 50,
					metadata: SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.hobbyDescription,
					hidden: true,
					bind: {
						value: '{newHobbiesText}',
						hidden: '{!hobbiesEditing}'
					}
				},
				{
					xtype: 'container',
					margin: '30 0 0 0',
					layout: {
						type: 'hbox',
						align: 'middle'
					},
					items: [
						{
							xtype: 'box',
							margin: '0 0 0 10',
							style: { fontWeight: 'bold' },
							html: SDSC.i18n.text.KEY47,
							hidden: true,
							bind: {
								hidden: '{memberSignatureHidden}'
							}
						},
						BC.component.Button.createButtonEdit({
							text: '',
							ui: 'small',
							margin: '2 0 10 20',
							handler: 'onSignatureEdit',
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{!memberSignatureEditButtonBehavior.visible}',
								disabled: '{memberSignatureEditButtonBehavior.disabled}'
							}
						}),
						BC.component.Button.createButtonSave({
							text: '',
							margin: '0 0 0 15',
							handler: 'onSignatureEditSave',
							hidden: true,
							bind: {
								hidden: '{!signatureEditing}',
								disabled: '{!signatureEditor.valid}'
							}
						}),
						BC.component.Button.createButtonCancel({
							text: '',
							margin: '0 0 0 2',
							handler: 'onSignatureEditCancel',
							hidden: true,
							bind: {
								hidden: '{!signatureEditing}'
							}
						})
					]
				},
				{
					xtype: 'box',
					margin: '0 10 0 10',
					flex: 1,
					hidden: true,
					style: {
						whiteSpace: 'pre'
					},
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.signature.name + ':htmlEncode}',
						hidden: '{!memberSignatureBehavior.visible}'
					}
				},
				{
					xtype: 'bcTextArea',
					reference: 'signatureEditor',
					margin: '0 10 0 10',
					flex: 1,
					width: '100%',
					minHeight: 50,
					metadata: SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.signature,
					hidden: true,
					bind: {
						value: '{newSignatureText}',
						hidden: '{!signatureEditing}'
					}
				},
				{
					xtype: 'container',
					margin: '30 0 0 0',
					layout: {
						type: 'hbox',
						align: 'middle'
					},
					items: [
						{
							xtype: 'box',
							html: SDSC.i18n.text.KEY60,
							style: { fontWeight: 'bold' },
							hidden: true,
							bind: {
								hidden: '{memberEmailNotificationTypeHidden}'
							}
						},
						BC.component.Button.createButtonEdit({
							text: '',
							ui: 'small',
							margin: '2 0 10 20',
							handler: 'onEmailNotificationTypeEdit',
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{!memberEmailNotificationTypeEditButtonBehavior.visible}',
								disabled: '{memberEmailNotificationTypeEditButtonBehavior.disabled}'
							}
						}),
						BC.component.Button.createButtonSave({
							text: '',
							margin: '0 0 0 15',
							handler: 'onEmailNotificationTypeEditSave',
							hidden: true,
							bind: {
								hidden: '{!emailNotificationTypeEditing}'
							}
						}),
						BC.component.Button.createButtonCancel({
							text: '',
							margin: '0 0 0 2',
							handler: 'onEmailNotificationTypeEditCancel',
							hidden: true,
							bind: {
								hidden: '{!emailNotificationTypeEditing}'
							}
						})
					]
				},
				{
					xtype: 'bcRadioGroup',
					columns: 2,
					usesPrimitiveValue: true,
					disabled: true,
					hidden: true,
					bind: {
						disabled: '{!emailNotificationTypeEditing}',
						hidden: '{!memberEmailNotificationTypeBehavior.visible}',
						value: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.emailNotificationType.name + '}'
					},
					defaults: {
						margin: '0 10 0 0'
					},
					items: [
						{
							inputValue: SDSC.EnumMetadata.system.EmailNotificationType.constants.DAILY.name,
							boxLabel: SDSC.i18n.text.KEY62
						}, {
							inputValue: SDSC.EnumMetadata.system.EmailNotificationType.constants.WEEKLY.name,
							boxLabel: SDSC.i18n.text.KEY64
						}, {
							inputValue: SDSC.EnumMetadata.system.EmailNotificationType.constants.MONTHLY.name,
							boxLabel: SDSC.i18n.text.KEY53
						}, {
							inputValue: SDSC.EnumMetadata.system.EmailNotificationType.constants.NONE.name,
							boxLabel: SDSC.i18n.text.KEY61,
							width: 100
						}
					]

				},
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						{
							xtype: 'button',
							margin: '15 0 10 0',
							text: SDSC.i18n.text.KEY36,
							iconCls: 'fa fa-user-plus',
							handler: 'onSendContactRequest',
							disabled: true,
							hidden: true,
							bind: {
								disabled: '{contactRequestButtonBehavior.disabled}',
								hidden: '{!contactRequestButtonBehavior.visible}'
							}
						},
						{
							xtype: 'button',
							margin: '15 0 10 0',
							text: SDSC.i18n.text.KEY54,
							iconCls: 'fa fa-user-times',
							handler: 'onDeleteContact',
							disabled: true,
							hidden: true,
							bind: {
								disabled: '{contactDeleteButtonBehavior.disabled}',
								hidden: '{!contactDeleteButtonBehavior.visible}'
							}
						},
						{
							xtype: 'button',
							margin: '15 0 10 15',
							text: SDSC.i18n.text.KEY39,
							iconCls: 'fa fa-envelope',
							handler: 'onSendEmail',
							disabled: true,
							hidden: true,
							bind: {
								disabled: '{sendEmailButtonBehavior.disabled}',
								hidden: '{!sendEmailButtonBehavior.visible}'
							}
						}
					]
				}
			]
		},
		{
			xtype: 'sdscActivityListWidget',
			title: SDSC.i18n.text.KEY42,
			flex: 1,
			margin: '0 0 0 10',
			listeners: {
				refresh: 'onActivityRefresh'
			},
			bind: {
				store: '{activityStore}'
			}
		}
	]
});
