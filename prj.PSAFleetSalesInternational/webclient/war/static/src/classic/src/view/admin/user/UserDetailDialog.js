/**
 * News detail dialog
 *
 * @author adam.dressler
 * @since 05.12.2017
 */
Ext.define('PSAFS.view.admin.user.UserDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsUserDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.TextField',
		'BC.data.Store',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.form.TagField',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.UserDetailOTOModel',
		'PSAFS.modelGen.admin.UserKamDistrictKeyValueOTOModel',
		'PSAFS.modelGen.admin.UserSalesAreaOTOModel',
		'PSAFS.view.admin.user.UserDetailDialogController',
		'PSAFS.view.admin.user.UserDetailDialogViewModel'
	],

	uses: [
		'BC.component.form.TagField'
	],

	viewModel: { type: 'psafsUserDetailDialogViewModel' },
	controller: 'psafsUserDetailDialogController',

	closable: false,
	layout: 'fit',
	modal: true,
	width: 900,
	maxHeight: 600,
	modeHolder: true,
	renderTo: Ext.getBody(),
	bind: {
		mode: '{newsDialogMode}',
		title: PSAFS.i18n.text.admin.title.USERS + '{modeTitle}'
	},

	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		bindToRecord: 'userDetailRecord',
		scrollable: 'y',
		markEditableFields: true,
		trackResetOnLoad: true,
		itemId: 'userDetailRecordSection',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonSave({
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onSave'
			}),
			PSAFS.component.Button.createButtonEdit({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onEdit',
				bind: {
					modeBehavior: '{editBtnMB}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onCancel'
			}),
			PSAFS.component.Button.createButtonClose({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
				handler: 'onClose'
			})],

		fieldDefaults: {
			labelWidth: 145,
			bindOn: 'both'
		},

		items: [
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.common.field.label.FIRSTNAME,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.firstName
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.common.field.label.LASTNAME,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.lastName
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.admin.user.field.label.LOGINNAME,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.loginName
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.admin.user.field.label.EXTERNALUSERIDENT,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.externalUserIdent
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.EMAIL,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.email,
				vtype: 'email',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			},
			{
				xtype: 'bcTextField',
				fieldLabel: PSAFS.i18n.text.common.field.label.PHONE,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.phone,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.user.field.label.ISACTIVE,
				metadata: PSAFS.modelGen.admin.UserDetailOTOModel.metadata.isActive,
				behavior: BC.utils.BehaviorUtils.behaviors.READ_ONLY
			},
			{
				xtype: 'box',
				style: 'border-top: 1px solid lightgrey;',
				margin: '8 0 0 0',
				width: '100%'
			},
			{
				xtype: 'container',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				padding: '14 0',
				itemId: 'userRoleSection',
				items: []
			}
		]
	},
	/**
	 * @param user {PSAFS.admin.UserDetailOTO}
	 */
	appendUserRoleSection: function (user) {
		const me = this,
			vm = me.getViewModel(),
			newItems = [];
		me.getComponent('userDetailRecordSection').getComponent('userRoleSection').removeAll();
		if (Ext.isArray(user.userRoleList) && user.userRoleList.length > 0) {
			for (let i = 0; i < user.userRoleList.length; i++) {
				const userRole = user.userRoleList[i];
				const newItem = Ext.create({
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					defaults: {
						flex: 1
					}
				});
				newItem.add({ xtype: 'component', html: '<span style="padding-left: 5px;">' + userRole.marketName + '</span>' });
				newItem.add({ xtype: 'component', html: '<span style="padding-left: 5px;">' + userRole.userRole.text + '</span>' });
				newItem.add({
					xtype: 'bcCheckBox',
					boxLabel: PSAFS.i18n.text.admin.user.UserDetailDialog.confidentialDataAccessible.LABEL,
					name: 'confidentialDataAccessible' + i,
					defaultBindProperty: null,
					disabled: true,
					modeBehavior: BC.utils.BehaviorUtils.isEnabled(userRole.isConfidentialDataAccessibleFieldPermissionLevel)? BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
					checked: userRole.confidentialDataAccessible,
					listeners: {
						change: function (cmp, newValue) {
							if (cmp.hasFocus) {
								const confidentialDataAccessibleNum = cmp.name.toString().replace('confidentialDataAccessible', "");
								const user = vm.get('userDetailRecord');
								user.userRoleList[confidentialDataAccessibleNum].confidentialDataAccessible = newValue;
							}
						}
					}
				});
				if (userRole.kamDistrictSupported) {
					newItem.add({
						xtype: 'bcTagField',
						name: 'salesKamDistrictList' + i,
						defaultBindProperty: null,
						height: "auto",
						value: userRole.kamDistrictList,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
						tagField: {
							xtype: 'psaTagField',
							queryMode: 'remote',
							filterPickList: true,
							editable: false,
							selectOnFocus: false,
							store: {
								type: 'bcStore',
								url: 'admin/readAvailableKamDistrictList.json',
								model: 'PSAFS.modelGen.admin.UserKamDistrictKeyValueOTOModel',
								proxy: {
									extraParams: {
										userRoleId: userRole.userRoleId,
										tContext: vm.get('tContext')
									}
								}
							},
							listeners: {
								select: function (combo, newRecord) {
									if (vm.get('newsDialogMode') !== BC.utils.BehaviorUtils.modes.view) {
										const userRoleListNum = combo.up('bcTagField').name.toString().replace('salesKamDistrictList', "");
										const user = vm.get('userDetailRecord');
										user.userRoleList[userRoleListNum].kamDistrictList = newRecord;
									}
								}
							}
						},
						displayField: {
							/**
							 * @param {PSAFS.admin.UserKamDistrictKeyValueOTO[]} value
							 * @returns {string}
							 */
							renderer: (value) => {
								let displayFieldValue = '';

								if (value) {
									for (let i = 0; i < value.length; i++) {
										if (i > 0) {
											displayFieldValue += ', ';
										}
										(value[i].assignedToOtherUser)
											? displayFieldValue += '<span class="assignedKamDistrict">' + value[i].text + '</span>'
											: displayFieldValue += value[i].text;
									}
								}
								return displayFieldValue;
							}
						},
						listeners: {
							afterrender: function (field) {
								field.updateBehavior(BC.utils.BehaviorUtils.behaviors.READ_ONLY);
							}
						},
						selectOnFocus: false,
						required: false,
						forceSelection: false
					});
					// newItem.updateBehavior(BC.utils.BehaviorUtils.behaviors.READ_ONLY);
				} else {
					newItem.add({ xtype: 'component', html: '<span style="padding-left: 5px;">' + userRole.text + '</span>' });

				}
				newItems.push(newItem);

				if (Ext.isArray(userRole.userSalesAreaList) && userRole.userSalesAreaList.length > 0) {
					for (let y = 0; y < userRole.userSalesAreaList.length; y++) {
						const userSalesArea = userRole.userSalesAreaList[y];
						const newItemSalesArea = Ext.create({
							xtype: 'container',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							defaults: {
								flex: 1
							}
						});
						newItemSalesArea.add({ xtype: 'component', html: '<span></span>' });//spacer
						newItemSalesArea.add({
							xtype: 'container',
							layout: {
								type: 'hbox',
								align: 'stretch'
							},
							items: [{
								xtype: 'component',
								html: '<span style="padding-left: 5px;">' + userSalesArea.mandant.text + '</span>',
								flex: 1
							}, {
								xtype: 'bcCheckBox',
								checked: userSalesArea.lkam,
								height: 'auto',
								width: 100,
								labelWidth: 40,
								fieldLabel: PSAFS.i18n.text.view.admin.user.UserDetailDialog.LKAM,
								bind: {
									disabled: '{userSalesAreaCheckboxDisabled}',
								},
								defaultBindProperty: null,
								name: 'lkam' + i + '_' + y,
								listeners: {
									change: function (cmp, value) {
										if (cmp.hasFocus) {
											const userRoleListNum = cmp.name.toString().replace('lkam', "").split('_')[0];
											const userSalesAreaListNum = cmp.name.toString().replace('lkam', "").split('_')[1];
											const user = vm.get('userDetailRecord');
											user.userRoleList[userRoleListNum].userSalesAreaList[userSalesAreaListNum].lkam = value;
										}
									}
								}
							}]
						});

						newItemSalesArea.add({
							xtype: 'bcTagField',
							name: 'salesAreaList' + i + '_' + y,
							defaultBindProperty: null,
							height: 'auto',
							tagField: {
								queryMode: 'remote',
								editable: false,
								selectOnFocus: false,
								store: {
									type: 'bcStore',
									url: 'admin/readAvailableSalesAreaList.json',
									model: 'PSAFS.modelGen.admin.UserSalesAreaOTOModel',
									proxy: {
										extraParams: {
											mandant: userSalesArea.mandant.id,
											userRoleId: userRole.userRoleId,
											tContext: vm.get('tContext')
										}
									}
								},
								listeners: {
									select: function (combo, newRecord) {
										if (vm.get('newsDialogMode') !== BC.utils.BehaviorUtils.modes.view) {
											const userRoleListNum = combo.up('bcTagField').name.toString().replace('salesAreaList', "").split('_')[0];
											const userSalesAreaListNum = combo.up('bcTagField').name.toString().replace('salesAreaList', "").split('_')[1];
											const user = vm.get('userDetailRecord');
											user.userRoleList[userRoleListNum].userSalesAreaList[userSalesAreaListNum].salesAreaList = newRecord;
										}
									}
								}
							},
							listeners: {
								afterrender: function (field) {
									field.updateBehavior(BC.utils.BehaviorUtils.behaviors.READ_ONLY);
								}
							},
							value: userSalesArea.salesAreaList,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							selectOnFocus: false,
							required: false,
							forceSelection: false
						});

						newItems.push(newItemSalesArea);
					}
				}
			}
			me.getComponent('userDetailRecordSection').getComponent('userRoleSection').add(newItems);
		}
	}
});