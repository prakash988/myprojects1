/**
 * Email Notification Configuration Dialog Controller
 *
 * @author ilja.meleskevic
 * @since 20.06.2023
 */
Ext.define('PSAFS.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsEmailNotificationConfigurationDialogController',

	requires: [
		'BC.component.form.CheckBox',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'Ext.form.FieldSet',
		'Ext.layout.container.VBox',
		'PSAFS.modelGen.admin.email.ChangedEmailNotificationConfigurationITOModel',
		'PSAFS.modelGen.admin.email.EmailNotificationConfigurationDetailOTOModel',
		'PSAFS.modelGen.admin.email.NewEmailNotificationConfigurationITOModel'
	],

	onRefresh: function () {

		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),

			url = (this.isCreate(vm))
				? 'admin/email/emailNotificationConfiguration/readEmailNotificationConfigurationDetailForNew.json'
				: 'admin/email/emailNotificationConfiguration/readEmailNotificationConfigurationDetail.json',
			params = (this.isCreate(vm))
				? {}
				: { emailNotificationConfigurationId: vm.get('emailNotificationConfigurationId') };

		/**
		 *
		 * @param groupListContainer - Ext.container.Container for checkboxes
		 * @param groupList - emailNotificationEventGroupList with checkbox items
		 */
		const renderEventGroup = (groupListContainer, groupList) => {
			this.setEventGroup(groupListContainer, groupList);
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.email.EmailNotificationConfigurationDetailOTO} */
				const data = result.data;

				if (result.success === true && data) {
					vm.set('emailNotificationConfigurationDetail', data);

					const groupListContainer = v.lookupReference('emailNotificationEventGroupList');
					const groupList = vm.get('emailNotificationConfigurationDetail').emailNotificationEventGroupList;
					groupListContainer.removeAll();
					renderEventGroup(groupListContainer, groupList);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * Check status of all checkboxes, so to check/uncheck main event group checkbox accordingly
	 */
	checkEventGroupCheckboxes: function () {
		const vm = this.getViewModel();
		const selectedItems = [];

		const eventItemList = vm.data.emailNotificationConfigurationDetail.emailNotificationEventGroupList[0].emailNotificationEventItemList

		eventItemList.forEach((eventItem, i) => {
			if (eventItem.selected) {
				selectedItems.push(eventItem);
			}
		});

		selectedItems.length
			? this.getViewModel().set('isEventGroupCheckboxChecked', true)
			: this.getViewModel().set('isEventGroupCheckboxChecked', false)
	},


	/**
	 *	Toggle all checkboxes with main event group checkbox
	 *
	 * @param checkbox - checkbox item for the whole eventGroup
	 * @param groupList - emailNotificationEventGroupList with checkbox items
	 */
	toggleEventGroupCheckboxes: function (checkbox, groupList) {
		if (checkbox.hasFocus) {
			groupList[0].emailNotificationEventItemList.forEach((eventItem) => {
				Ext.getCmp(eventItem.eventType.id).setValue(checkbox.value);
			})
		}

		this.checkEventGroupCheckboxes();
	},


	/**
	 *	Create main checkbox for the whole event group
	 *
	 * @param groupList - emailNotificationEventGroupList with checkbox items
	 * @returns {bcCheckBox} - eventItem checkbox
	 */
	eventGroupCheckbox: function (groupList) {
		return {
			xtype: 'bcCheckBox',
			defaultBindProperty: null,
			fieldLabel: groupList[0].emailNotificationEventGroupName,
			labelWidth: 320,
			name: groupList[0].emailNotificationEventGroupName,
			eventTypeId: groupList[0].emailNotificationEventGroupName,
			bind: {
				disabled: '{checkboxesDisabled}',
				value: '{isEventGroupCheckboxChecked}',
			},
			listeners: {
				change: function (checkbox) {
					checkbox.lookupController().toggleEventGroupCheckboxes(checkbox, groupList);
				}
			},
		}
	},

	/**
	 * Create event group with checkboxes
	 *
	 * @param groupListContainer - Ext.container.Container for checkboxes
	 * @param groupList - emailNotificationEventGroupList with checkbox items
	 */

	setEventGroup: function (groupListContainer, groupList) {
		const listItems = [];

		//add the main checkbox for the whole event group as the first eventGroup item
		listItems.push(this.eventGroupCheckbox(groupList));

		groupList.forEach((groupItem) => {

			groupItem.emailNotificationEventItemList.forEach((eventItem, i) => {

				listItems.push(
					{
						xtype: 'bcCheckBox',
						defaultBindProperty: null,
						fieldLabel: eventItem.eventType.text,
						labelWidth: 320,
						name: 'eventType',
						checked: eventItem.selected,
						eventTypeId: eventItem.eventType.id,
						id: eventItem.eventType.id,
						bind: {
							disabled: '{checkboxesDisabled}'
						},
						listeners: {
							change: function (checkbox) {
								this.value
									? eventItem.selected = true
									: eventItem.selected = false;
								checkbox.lookupController().checkEventGroupCheckboxes();

							},
						},
					}
				)
			});

			groupListContainer.add(
				{
					xtype: 'fieldset',
					title: groupItem.emailNotificationEventGroupName,
					labelWidth: 150,
					layout: 'vbox',
					style: { margin: '10px', align: 'stretch'},
					items: listItems,
				}
			);
			this.setEventItemsPadding(groupList);
		})
	},

	/**
	 *	Set padding-left for event group main checkbox label and event group items
	 *
	 * @param groupList - emailNotificationEventGroupList with checkbox items
	 */
	setEventItemsPadding: function (groupList) {
		const fieldset = document.getElementsByTagName('fieldset');
		const listItemsLabels = fieldset[0].children[1].querySelectorAll('.x-form-item-label-text');
		document.querySelector('.x-fieldset-body').setAttribute('style', 'padding-left: 5px');

		listItemsLabels.forEach((item) => {
			if (!item.innerText.includes(groupList[0].emailNotificationEventGroupName)) {
				item.setAttribute('style', 'padding-left: 20px');
			}
		})
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onEdit: function (component, e) {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancelEdit: function (component, e) {

		if (this.getViewModel().get('dialogMode') === BC.utils.BehaviorUtils.modes.edit) {
			this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();

		} else {
			this.getView().destroy();
		}
	},

	onSave: function () {
		const me = this,
			v = this.getView();

		v.setLoading(true);

		if (!v.getForm().isValid()) {
			v.setLoading(false);
			return;
		}

		const vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'admin/email/emailNotificationConfiguration/createEmailNotificationConfiguration.json'
				: 'admin/email/emailNotificationConfiguration/modifyEmailNotificationConfiguration.json',
			params = (this.isCreate(vm))
				? this.createNewEmailNotificationConfigurationITO(vm)
				: this.createChangedEmailNotificationConfigurationITO(vm);

		v.setLoading(false);
		me.doSave(url, params);
	},

	/**
	 *	Collect all selected checkboxes from event group for ITO
	 *
	 * @param vm - ViewModel
	 * @returns - collection of CHECKED eventItems checkboxes
	 */
	collectCheckedEventItems: function (vm) {
		const updatedConfigurationDetail = vm.get('emailNotificationConfigurationDetail');
		const eventTypeList = [];

		updatedConfigurationDetail.emailNotificationEventGroupList.forEach((groupItem) => {
			groupItem.emailNotificationEventItemList.forEach((eventItem) => {
				if (eventItem.selected) {
					eventTypeList.push(eventItem.eventType.id);
				}
			})
		})

		return eventTypeList;
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.admin.email.NewEmailNotificationConfigurationITO}
	 */
	createNewEmailNotificationConfigurationITO: function (vm) {
		/** @type {PSAFS.admin.email.NewEmailNotificationConfigurationITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('emailNotificationConfigurationDetail'), PSAFS.modelGen.admin.email.NewEmailNotificationConfigurationITOModel.metadata);

		if (r.userId) {
			r.email = null;
		}
		r.emailNotificationEventTypeList = this.collectCheckedEventItems(vm);

		return r;
	},


	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.admin.email.ChangedEmailNotificationConfigurationITO}
	 */
	createChangedEmailNotificationConfigurationITO: function (vm) {
		/** @type {PSAFS.admin.email.ChangedEmailNotificationConfigurationITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('emailNotificationConfigurationDetail'), PSAFS.modelGen.admin.email.ChangedEmailNotificationConfigurationITOModel.metadata);
		if (r.userId) {
			r.email = null;
		}
		r.emailNotificationEventTypeList = this.collectCheckedEventItems(vm);
		return r;
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onDelete: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.common.msg.DELETE_ITEM_CONFIRMATION,
			function (button) {
				if (button === 'yes') {

					v.setLoading();

					const params = {
						emailNotificationConfigurationId: vm.get('emailNotificationConfigurationId'),
						changeTimestamp: vm.get('emailNotificationConfigurationDetail.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'admin/email/emailNotificationConfiguration/deleteEmailNotificationConfiguration.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('datachanged');
								v.destroy();
							}
						})
						.always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	doSave: function (url, params) {

		const v = this.getView(),
			vm = this.getViewModel(),
			me = this;

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success === true) {
					const data = result.data;

					if (me.isCreate(vm)) {
						vm.set('emailNotificationConfigurationId', data.id);
					}
					v.fireEvent('datachanged');
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}

			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @returns {boolean}
	 */
	isCreate: function (vm) {
		return (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onMarketSelect: function (combo, newValue, oldValue) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('selectedMarket', newValue);
		vm.set('userFieldDisabled', false);
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onUserSelect: function (combo, newValue, oldValue) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('selectedUser', newValue);
		vm.set('emailTextFieldDisabled', true);
		if ((combo.hasFocus || (combo.picker && combo.picker.hasFocus)) && vm.get('dialogMode') !== BC.utils.BehaviorUtils.modes.view) {
			v.lookupReference('emailNotificationComboboxEmail').setValue(null);
		}
	},
});