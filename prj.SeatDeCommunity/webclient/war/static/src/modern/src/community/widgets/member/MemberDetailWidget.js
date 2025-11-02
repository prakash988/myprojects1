/**
 *
 * @author adam.dressler
 * @since 04.12.2018
 */
Ext.define('SDSC.community.widgets.member.MemberDetailWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscMemberDetailWidget',

	requires: [
		'BC.Button',
		'BC.component.DialogWindow',
		'BC.component.ImageCropBox',
		'BC.field.TextArea',
		'Ext.field.FileButton',
		'Ext.field.FileButton',
		'Ext.field.Radio',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.community.member.MemberDetailOTOModel',
		'SDSC.view.component.ImageBox'
	],

	controller: 'sdscMemberDetailWidgetController',
	viewModel: {
		type: 'sdscMemberDetailWidgetViewModel'
	},

	constructor: function () {
		this.callParent(arguments);
		this.setTitle(SDSC.i18n.text.STECKBRIEF);
	},

	listeners: {
		onWidgetInit: 'onWidgetInit'
	},

	getCropDialog: function () {
		if (!this.cropDialog) {
			this.cropDialog = this.add({
				xtype: 'bcDialogWindow',
				lazyConfigName: 'cropDialog',
				title: SDSC.i18n.text.KEY65,
				modal: true,
				constrain: true,
				layout: {
					type: 'vbox',
					align: 'center'
				},
				listeners: {
					show: 'onCropDialogShow'
				},
				items: [
					{
						xtype: 'bcImageCropBox',
						cropRatio: '1:1',
						squareCrop: true,
						preserveRatio: true,
						bind: {
							file: '{imageFile}',
							cropData: '{imageCropData}'
						}
					}
				],
				buttons: [
					'->',
					BC.Button.createButtonSave({
						handler: 'onImageCropOk',
						text: SDSC.i18n.text.ZUSCHNEIDEN,
						ui: 'action round',
						disabled: true,
						margin: '0 10 0 0',
						bind: {
							disabled: '{!imageCropData}'
						}
					}),
					BC.Button.createButtonCancel({
						ui: 'round grey',
						handler: function () {
							this.lookupViewModel().set('imageFile', null);
							this.up('bcDialogWindow').hide();
							this.up('sdscMemberDetailWidget').lookupController().onImageModifyCancel();
						}
					})
				]
			})
		}

		return this.cropDialog;
	},

	innerCls: 'default-margin',

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [

		{
			xtype: 'container',
			layout: 'hbox',
			pack: 'space-between',
			height: 128,
			items: [
				{ flex: { grow: 1 } },
				{
					xtype: 'sdscImageBox',
					listeners: {
						imageReady: 'onImageCrop'
					},
					centered: true,
					height: 128,
					width: 128,
					setEditHidden: function (val) {
						this.setMargin(val ? 0 : '0 0 0 35');
					},
					bind: {
						imageId: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.memberImageId.name + '}',
						// Not yet implemented in image box
						imageFile: '{imageFile}',
						cropData: '{imageCropData}'
						// allowImageDrop: '{!memberImageEditButtonBehavior.disabled}',
						// editHidden: '{memberImageEditHidden}'
					}
				},
				{
					xtype: 'container',
					flex: { grow: 1 },
					layout: {
						type: 'hbox',
						pack: 'end'
					},
					defaults: {
						text: '',
						height: 34,
						hidden: true
					},
					items: [
						{
							xtype: 'filebutton',
							iconCls: 'x-fas fa-pencil',
							ui: 'noborder',
							margin: '2 0 10 20',
							disabled: true,
							bind: {
								file: '{imageFile}',
								hidden: '{!memberImageEditButtonBehavior.visible}',
								disabled: '{memberImageEditButtonBehavior.disabled}'
							},
							setFile: function (file) {
								if (!file) {
									// this.reset();
								}
							},
							getOrientation: function (file, callback) {
								var reader = new FileReader();

								reader.onload = function (event) {
									var view = new DataView(event.target.result);

									if (view.getUint16(0, false) !== 0xFFD8) return callback(-2);

									var length = view.byteLength,
										offset = 2;

									while (offset < length) {
										var marker = view.getUint16(offset, false);
										offset += 2;

										if (marker === 0xFFE1) {
											if (view.getUint32(offset += 2, false) != 0x45786966) {
												return callback(-1);
											}
											var little = view.getUint16(offset += 6, false) == 0x4949;
											offset += view.getUint32(offset + 4, little);
											var tags = view.getUint16(offset, little);
											offset += 2;

											for (var i = 0; i < tags; i++)
												if (view.getUint16(offset + (i * 12), little) == 0x0112)
													return callback(view.getUint16(offset + (i * 12) + 8, little));
										} else if ((marker & 0xFF00) != 0xFF00) break;
										else offset += view.getUint16(offset, false);
									}
									return callback(-1);
								};

								reader.readAsArrayBuffer(file.slice(0, 64 * 1024));
							},
							drawRotated: function (degrees, mirror, image, canvas, me) {
								var ctx = canvas.getContext("2d"),
									cw = canvas.width,
									ch = canvas.height;

								ctx.clearRect(0, 0, canvas.width, canvas.height);
								ctx.save();

								if (degrees === 0) {
									if (mirror) {
										ctx.scale(-1, 1);
										ctx.drawImage(image, 0, 0, cw * -1, ch);
									}
								}

								if (degrees === 90) {
									canvas.width = ch;
									canvas.height = cw;
									cw = canvas.width;
									ch = canvas.height;

									ctx.translate(cw, ch / cw);
									ctx.rotate(90 * Math.PI / 180);

									if (mirror) {
										ctx.scale(-1, 1);
										ctx.drawImage(image, 0, 0, ch * -1, cw);
									} else {
										ctx.drawImage(image, 0, 0);
									}
								}

								if (degrees === 180) {
									canvas.width = image.width;
									canvas.height = image.height;

									ctx.translate(canvas.width, canvas.height);
									ctx.rotate(degrees * Math.PI / 180);

									if (mirror) {
										ctx.scale(-1, 1);
										ctx.drawImage(image, 0, 0, cw * -1, ch);
									} else {
										ctx.drawImage(image, 0, 0);
									}
								}

								if (degrees === 270) {
									canvas.width = ch;
									canvas.height = cw;

									ctx.translate(canvas.width / 2, canvas.height / 2);
									ctx.rotate(degrees * Math.PI / 180);

									if (mirror) {
										ctx.scale(-1, 1);
										ctx.drawImage(image, -image.width / 2, -image.height / 2);
									} else {
										ctx.drawImage(image, -image.width / 2, -image.height / 2);
									}
								}

								ctx.restore();

								canvas.toBlob(function (blob) {
									var newImg = document.createElement('img'),
										url = URL.createObjectURL(blob);

									var file1 = new File([blob], "capture.jpg", {
										type: 'image/png'
									});

									newImg.src = url;
									me.publishState('file', file1)
								}, 'image/jpeg');
							},
							listeners: {
								change: function () {
									var me = this,
										fileList = this.getFiles(),
										img = new Image,
										file;

									if (fileList.length > 0) {
										file = fileList[0];
										me.getOrientation(file, function (orientation) {

											img.onload = function () {
												var canvas = document.createElement('canvas');

												canvas.width = img.width;
												canvas.height = img.height;

												if (orientation === 1 || orientation <= 0) {
													me.publishState('file', file);
													return
												}

												if (orientation === 2) {
													me.drawRotated(0, true, img, canvas, me);
													return;
												}

												if (orientation === 3) {
													me.drawRotated(180, false, img, canvas, me);
													return;
												}

												if (orientation === 4) {
													me.drawRotated(180, true, img, canvas, me);
													return;
												}

												if (orientation === 5) {
													me.drawRotated(270, true, img, canvas, me);
													return;
												}

												if (orientation === 6) {
													me.drawRotated(90, false, img, canvas, me);
													return;
												}

												if (orientation === 7) {
													me.drawRotated(90, true, img, canvas, me);
													return;
												}

												if (orientation === 8) {
													me.drawRotated(270, false, img, canvas, me);
													return;
												}

												me.publishState('file', file);
											};

											img.src = URL.createObjectURL(file, img.width, img.height);
										});
									}
								}
							}
						},
						BC.Button.createButtonSave({
							handler: 'onImageSave',
							ui: 'action round',
							text: '',
							bind: {
								hidden: '{!imageCropData}'
							}
						}),
						BC.Button.createButtonCancel({
							handler: 'onImageModifyCancel',
							ui: 'grey round',
							cls: 'default-button-margin-left',
							text: '',
							bind: {
								hidden: '{!imageCropData}'
							}
						})
					]
				}
			]
		},
		{
			xtype: 'container',
			margin: '4 0 0 0',
			height: 30,
			items: [
				{
					xtype: 'component',
					style: {
						fontWeight: 'bold',
						fontSize: '1.5em'
					},
					centered: true,
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.displayName.name + '}'
					}
				}
			]
		},
		{
			xtype: 'container',
			margin: '30 0 0 0',
			height: 24,
			bind: {
				hidden: '{!memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerName.name + '}'
			},
			items: [
				{
					xtype: 'component',
					centered: true,
					style: { fontWeight: 'bold' },
					height: 24,
					bind: {
						html: SDSC.i18n.text.KEY38
					}
				}
			]
		},
		{
			xtype: 'container',
			height: 20,
			bind: {
				hidden: '{!memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerName.name + '}'
			},
			items: [
				{
					xtype: 'component',
					centered: true,
					height: 20,
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerName.name + '}'
					}
				}
			]
		},
		{
			xtype: 'container',
			height: 20,
			bind: {
				hidden: '{!memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerStreet.name + '}'
			},
			items: [
				{
					xtype: 'component',
					centered: true,
					height: 20,
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerStreet.name + '}'
					}
				}
			]
		},
		{
			xtype: 'container',
			height: 20,
			bind: {
				hidden: '{!memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerZipAndCity.name + '}'
			},
			items: [
				{
					xtype: 'component',
					centered: true,
					height: 20,
					bind: {
						html: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.dealerZipAndCity.name + '}'
					}
				}
			]
		},
		{
			xtype: 'container',
			layout: {
				type: 'hbox',
				pack: 'space-between'
			},
			margin: '20 0 0 0',
			items: [
				{ flex: { grow: 1 } },
				{
					style: { fontWeight: 'bold' },
					html: SDSC.i18n.text.HOBBYS_UND_INTERESSEN
					// !!! whole container is hidden in some cases when centered: true,
					// centered: true,
				},
				{
					xtype: 'container',
					flex: { grow: 1 },
					layout: {
						type: 'hbox',
						pack: 'end'
					},

					items: [
						BC.Button.createButtonEdit({
							text: '',
							ui: 'noborder',
							handler: 'onHobbiesEdit',
							hidden: true,
							disabled: true,
							bind: {
								behavior: '{memberHobbiesEditButtonBehavior}'
							}
						}),
						BC.Button.createButtonSave({
							text: '',
							handler: 'onHobbiesEditSave',
							ui: 'action round',
							cls: 'default-button-margin-left',
							hidden: true,
							bind: {
								hidden: '{!hobbiesEditing}',
								disabled: '{!hobbiesEditor.valid}'
							}
						}),
						BC.Button.createButtonCancel({
							text: '',
							handler: 'onHobbiesEditCancel',
							ui: 'grey round',
							cls: 'default-button-margin-left',
							hidden: true,
							bind: {
								hidden: '{!hobbiesEditing}'
							}
						})
					]
				}
			]
		},
		{
			xtype: 'bcTextArea',
			reference: 'hobbiesEditor',
			flex: 1,
			width: '100%',
			minHeight: 60,
			cls: 'highlight-enabled text-area-padding',
			//metadata: SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.hobbyDescription, //PDA do not use "metadata" or "name" othervise there will be problem with references
			disabled: true,
			bind: {
				value: '{newHobbiesText}',
				disabled: '{!hobbiesEditing}'
			}
		},
		{
			xtype: 'container',
			hidden: true,
			bind: {
				hidden: '{memberSignatureHidden}'
			},
			layout: {
				type: 'hbox',
				pack: 'space-between'
			},
			margin: '30 0 0 0',
			items: [
				{ flex: { grow: 1 } },
				{
					html: SDSC.i18n.text.KEY47,
					style: { fontWeight: 'bold' },
					// centered: true
				},
				{
					xtype: 'container',
					flex: { grow: 1 },
					layout: {
						type: 'hbox',
						pack: 'end'
					},

					items: [
						BC.Button.createButtonEdit({
							text: '',
							handler: 'onSignatureEdit',
							ui: 'noborder',
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{!memberSignatureEditButtonBehavior.visible}',
								disabled: '{memberSignatureEditButtonBehavior.disabled}'
							}
						}),
						BC.Button.createButtonSave({
							text: '',
							handler: 'onSignatureEditSave',
							ui: 'action round',
							cls: 'default-button-margin-left',
							hidden: true,
							bind: {
								hidden: '{!signatureEditing}',
								disabled: '{!signatureEditor.valid}'
							}
						}),
						BC.Button.createButtonCancel({
							text: '',
							handler: 'onSignatureEditCancel',
							ui: 'grey round',
							cls: 'default-button-margin-left',
							hidden: true,
							bind: {
								hidden: '{!signatureEditing}'
							}
						})
					]
				}
			]
		},
		{
			xtype: 'bcTextArea',
			reference: 'signatureEditor',
			cls: 'highlight-enabled text-area-padding',
			margin: '0 10 0 10',
			flex: 1,
			width: '95%',
			minHeight: 80,
			scrollable: 'y',
			hidden: true,
			//metadata: SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.signature,   //PDA do not use "metadata" or "name" othervise there will be problem with references
			bind: {
				hidden: '{memberSignatureHidden}',
				value: '{newSignatureText}',
				disabled: '{!signatureEditing}'
			}
		},
		{
			xtype: 'container',
			hidden: true,
			bind: {
				hidden: '{memberEmailNotificationTypeHidden}'
			},
			layout: {
				type: 'hbox',
				pack: 'space-between'
			},
			margin: '30 0 0 0',
			items: [
				{ flex: { grow: 1 } },
				{
					style: { fontWeight: 'bold' },
					html: SDSC.i18n.text.KEY60,
					// centered: true
				},
				{
					xtype: 'container',
					flex: { grow: 1 },
					layout: {
						type: 'hbox',
						pack: 'end'
					},

					items: [
						BC.Button.createButtonEdit({
							text: '',
							handler: 'onEmailNotificationTypeEdit',
							ui: 'noborder',
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{!memberEmailNotificationTypeEditButtonBehavior.visible}',
								disabled: '{memberEmailNotificationTypeEditButtonBehavior.disabled}'
							}
						}),
						BC.Button.createButtonSave({
							text: '',
							handler: 'onEmailNotificationTypeEditSave',
							ui: 'action round',
							cls: 'default-button-margin-left',
							hidden: true,
							bind: {
								hidden: '{!emailNotificationTypeEditing}'
							}
						}),
						BC.Button.createButtonCancel({
							text: '',
							handler: 'onEmailNotificationTypeEditCancel',
							ui: 'grey round',
							cls: 'default-button-margin-left',

							hidden: true,
							bind: {
								hidden: '{!emailNotificationTypeEditing}'
							}
						})
					]
				}
			]
		},
		{
			xtype: 'panel',
			hidden: true,
			bind: {
				hidden: '{!memberEmailNotificationTypeBehavior.visible}'
			},
			defaults: {
				defaults: {
					margin: '0 10 0 0'
				}
			},
			layout: {
				type: 'hbox',
				pack: 'center'
			},
			width: '100%',
			items: [
				{
					items: [
						{
							xtype: 'radiofield',
							value: SDSC.EnumMetadata.system.EmailNotificationType.constants.DAILY.name,
							boxLabel: SDSC.i18n.text.KEY62,
							name: 'memberDetailData.emailNotificationType',
							disabled: true,
							bind: {
								value: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.emailNotificationType.name + '}',
								checked: "{memberDetailData.emailNotificationType == 'DAILY'}",
								disabled: '{!emailNotificationTypeEditing}'
							},
							listeners: {
								check: 'onEmailNotificationTypeChecked'
							}
						},
						{
							xtype: 'radiofield',
							value: SDSC.EnumMetadata.system.EmailNotificationType.constants.MONTHLY.name,
							boxLabel: SDSC.i18n.text.KEY53,
							name: 'memberDetailData.emailNotificationType',
							disabled: true,
							bind: {
								value: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.emailNotificationType.name + '}',
								checked: "{memberDetailData.emailNotificationType == 'MONTHLY'}",
								disabled: '{!emailNotificationTypeEditing}'
							},
							listeners: {
								check: 'onEmailNotificationTypeChecked'
							}
						}
					]
				},
				{
					items: [
						{
							xtype: 'radiofield',
							value: SDSC.EnumMetadata.system.EmailNotificationType.constants.WEEKLY.name,
							boxLabel: SDSC.i18n.text.KEY64,
							name: 'memberDetailData.emailNotificationType',
							disabled: true,
							bind: {
								value: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.emailNotificationType.name + '}',
								checked: "{memberDetailData.emailNotificationType == 'WEEKLY'}",
								disabled: '{!emailNotificationTypeEditing}'
							},
							listeners: {
								check: 'onEmailNotificationTypeChecked'
							}
						},
						{
							xtype: 'radiofield',
							value: SDSC.EnumMetadata.system.EmailNotificationType.constants.NONE.name,
							boxLabel: SDSC.i18n.text.KEY61,
							name: 'memberDetailData.emailNotificationType',
							disabled: true,
							bind: {
								value: '{memberDetailData.' + SDSC.modelGen.community.member.MemberDetailOTOModel.metadata.emailNotificationType.name + '}',
								checked: "{memberDetailData.emailNotificationType == 'NONE'}",
								disabled: '{!emailNotificationTypeEditing}'
							},
							listeners: {
								check: 'onEmailNotificationTypeChecked'
							}
						}
					]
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
					ui: 'action round large',
					cls: 'icon-white',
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
					ui: 'action round large',
					iconCls: 'fa fa-user-times',
					handler: 'onDeleteContact',
					cls: 'icon-white',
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
					ui: 'action round large',
					cls: 'icon-white',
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
});
