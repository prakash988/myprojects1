/**
 *
 * @author adam.dressler
 * @since 28.11.2018
 */
Ext.define('SDSC.community.widgets.member.MemberTableWidget', {
		extend: 'SDSC.component.widget.AbstractListWidget',
		alias: 'widget.sdscMemberTableWidget',

		requires: [
			'BC.EnumMetadata',
			'Ext.layout.HBox',
			'Ext.tip.ToolTip',
			'SDSC.view.component.ImageBox'
		],

		controller: /*  */ 'sdscMemberTableWidgetController',
		viewModel: { type: 'sdscMemberTableWidgetViewModel' },

		listeners: {
			contactRefused: 'contactRefused',
			contactAccepted: 'contactAccepted'
		},

		padding: 15,

		// layout: {
		// 	type: 'float'
		// },

		title: 'title',

		// flex: { grow: 1 },

		// flex: Ext.ieVersion ? null : { grow: 1 },

		bind: {
			widgetStore: '{memberStore}'
		},


		constructor: function () {
			this.callParent(arguments);
			this.add({
				xtype: 'component',
				reference: 'noPendingContactMsg',
				hidden: true,
				html: SDSC.i18n.text.ZURZEIT_KEINE_KONTAKTANFRAGEN
			});
		},

		/**
		 *
		 * @param {String} newWidgetType
		 */
		updateWidgetType: function (newWidgetType) {
			this.getViewModel().set('widgetType', newWidgetType);
			this.setTitle(this.lookupController().getWidgetTitle(newWidgetType));
		},

		getRecordComponent: function (record) {
			var me = this,
				cMemberContactState = SDSC.EnumMetadata.community.MemberContactState.constants,
				recordData = record.getData(),
				isPossibleToViewMember = BC.EnumMetadata.permissionLevel.constants.ENABLED.name === recordData.memberViewingPermissionLevel;

			var getImageSize = function () {
				var imageSize = 127;

				if (me.getWidgetType() === SDSC.EnumMetadata.view.WidgetType.constants.LOGGED_IN_MEMBER_LIST.name) {
					var layoutIdent = me.layoutIdent ? me.layoutIdent : null;
					if (layoutIdent) {
						if (layoutIdent >= 4) {
							imageSize = 127;
						} else if (layoutIdent >= 3) {
							imageSize = 95;
						} else if (layoutIdent >= 2) {
							imageSize = 80;
						} else {
							imageSize = 127;
						}
					}
				}

				if (me.getWidgetType() === SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_CONTACT_LIST.name) {
					imageSize = 80;
				}

				if (me.getWidgetType() === SDSC.EnumMetadata.view.WidgetType.constants.MEMBER_PENDING_CONTACT_LIST.name) {
					imageSize = 85;
				}

				return imageSize
			};

			var config = {
				xtype: 'container',
				margin: 7,
				maxHeight: 175,
				maxWidth: 130,
				style: {
					cursor: isPossibleToViewMember ? 'pointer' : 'auto',
					backgroundColor: '#fff'
				},
				listeners: {
					click: {
						fn: function () {
							if (isPossibleToViewMember) {
								me.lookupController().redirectTo(record, true);
							}
						},
						element: 'element'
					}
				},
				layout: 'vbox',
				items: [
					{
						xtype: 'container',
						layout: 'hbox',
						items: [
							{
								flex: 1
							},
							{
								xtype: 'sdscImageBox',
								imageId: recordData.memberImageId,
								member: recordData,
								imageSize: getImageSize() - 18,
								items: [
									{
										flex: 0.5
									},
									{
										layout: 'hbox',
										items: [
											{
												xtype: 'container',
												cls: 'x-fas fa-check fa-2x',
												hidden: recordData.memberContactState !== cMemberContactState.INCOMING_REQUEST.name,
												height: 26,
												width: 26,
												tooltip: SDSC.i18n.text.KEY57,
												style: {
													color: '#0f0',
													'padding-top': '4px',
													'padding-left': '2px',
													'background-color': 'white',
													'border-radius': '50%',
													border: '2px solid grey',
													'font-size': '1.5em',
													'margin-left': '5px'
												},
												padding: '5 0 0 0',
												listeners: {
													click: function (e) {
														e.stopPropagation();
														me.fireEvent('contactAccepted', recordData);
													},
													element: 'element'
												}
											},
											{ flex: 1 },
											{
												xtype: 'container',
												cls: 'x-fas fa-times fa-2x',
												hidden: recordData.memberContactState !== cMemberContactState.INCOMING_REQUEST.name,
												height: 25,
												width: 26,
												style: {
													color: '#f00',
													'padding-top': '3px',
													'padding-left': '6px',
													'background-color': 'white',
													'border-color': 'white',
													'border-radius': '50%',
													border: '2px solid grey',
													'font-size': '1.5em',
													'margin-right': '5px'
												},
												padding: '5 0 0 0',
												tooltip: SDSC.i18n.text.KEY56,
												listeners: {
													click: function (e) {
														var cmp = this.component.up('sdscMemberImageBox');
														e.stopPropagation();
														me.fireEvent('contactRefused', recordData);
													},
													element: 'element'
												}
											}
										]
									}
								]
							},
							{
								flex: 1
							}
						]
					},
					{
						xtype: 'container',
						layout: 'vbox',
						items: [
							{
								xtype: 'container',
								margin: '3 0 0 5',
								style: {
									fontWeight: 'bold',
									'text-align': 'center'
								},
								html: "<span style='display: inline-block;overflow: hidden;white-space: nowrap;text-overflow: ellipsis; color: #a3a2a2; max-width:" + (getImageSize() - 25) + "px'>" + recordData.firstName.charAt(0) + '. ' + recordData.lastName + '</span>'
							}
						],
						tooltip: function () {
							var displayName = recordData.displayName,
								hobby = recordData.hobbyDescription,
								signature = recordData.signature,
								html = '';

							html += '<strong>';
							html += displayName;
							html += '</strong>';
							html += recordData.online ? ' (online)' : '';
							html += '<br>';

							if (hobby) {
								html += '<strong>' + SDSC.i18n.text.KEY44 + '<br></strong>';
								html += hobby;
								html += '<br>'
							}
							if (signature) {
								html += '<strong>' + SDSC.i18n.text.KEY78 + '<br></strong>';
								html += signature;
								html += '<br>'
							}

							return html
						}(),
						afterrender: function (c) {
							var displayName = recordData.displayName,
								hobby = recordData.hobbyDescription,
								signature = recordData.signature,
								html = '';

							html += '<strong>';
							html += displayName;
							html += '</strong><br>';

							if (hobby) {
								html += '<strong>' + SDSC.i18n.text.KEY44 + '<br></strong>';
								html += hobby;
								html += '<br>'
							}
							if (signature) {
								html += '<strong>' + SDSC.i18n.text.KEY78 + '<br></strong>';
								html += signature;
								html += '<br>'
							}

							Ext.create('Ext.tip.ToolTip', {
								target: c,
								html: html
							});
						}
					}
				]
			};

			return config
		}
	}
);
