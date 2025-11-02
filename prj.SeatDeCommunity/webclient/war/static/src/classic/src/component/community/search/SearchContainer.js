/**
 * Search container
 *
 * @author simon.kohout
 * @since 30.05.2017
 */
Ext.define('SDSC.component.community.search.SearchContainer', {
	extend: 'Ext.Container',
	alias: 'widget.sdscSearchContainer',

	mixins: ['SDSC.mixin.SearchMixin'],

	requires: [
		'Ext.layout.container.VBox'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.field.Checkbox',
		'Ext.layout.container.HBox',
		'SDSC.i18n'
	],

	config: {
		/**
		 * Configuration for checkboxes
		 *
		 * {{forumCheckbox: {value: (boolean), behaviour: *}, memberCheckbox: {value: (boolean), behaviour: *}
		 */
		checkboxConfig: undefined
	},

	publishes: {
		searchParams: 1
	},

	forumArticleCheckboxBindDescriptor: undefined,


	checkboxesFirst: false,

	defaultListenerScope: true,

	updateCheckboxConfig: function (checkboxConfig) {
		var me = this,
			forumCheckbox = me.down('#forumCheckbox'),
			memberCheckbox = memberCheckbox = me.down('#memberCheckbox'),
			forumValue = forumCheckbox.getValue(),
			memberValue = memberCheckbox.getValue(),
			forumCheckboxBehavior = null,
			memberCheckboxBehavior = null;

		if (Ext.isObject(checkboxConfig)) {
			if (checkboxConfig.forumCheckbox) {
				var forumCheckboxCfg = checkboxConfig.forumCheckbox;
				forumCheckboxBehavior = forumCheckboxCfg.behavior;
			}
			if (checkboxConfig.memberCheckbox) {
				var memberCheckboxCfg = checkboxConfig.memberCheckbox;
				memberCheckboxBehavior = memberCheckboxCfg.behavior;
			}
		}

		forumCheckbox.setBehavior(forumCheckboxBehavior);
		memberCheckbox.setBehavior(memberCheckboxBehavior);

		if ((memberValue && !forumValue) || (!memberValue && forumValue)) {
			var disabledCheckbox;
			if (memberValue) {
				disabledCheckbox = memberCheckbox;
			} else {
				disabledCheckbox = forumCheckbox;
			}
			disabledCheckbox.setDisabled(true);
		}

	},

	updateSearchParams: function (searchParams) {
		var me = this,
			forumCheckbox = me.down('#forumCheckbox'),
			memberCheckbox = me.down('#memberCheckbox'),
			combo = me.down('#combo');

		if (Ext.isObject(searchParams)) {
			if (searchParams.searchMembers !== memberCheckbox.getValue()) {
				memberCheckbox.setValue(searchParams.searchMembers);
			}
			if (searchParams.searchForumArticles !== forumCheckbox.getValue()) {
				forumCheckbox.setValue(searchParams.searchForumArticles);
			}
			if (searchParams.searchValue !== combo.getValue()) {
				combo.setValue(searchParams.searchValue);
			}
		}

	},

	/**
	 * @param {Ext.form.field.Text} component
	 * @param {Ext.event.Event} e
	 */
	onSearchComboKeyPress: function (component, e) {
		//noinspection JSUnresolvedVariable
		if (e.ENTER === e.getKey()) {
			this.executeSearch();

		}
	},

	/**
	 * @param {Ext.data.Store} store
	 */
	beforeStoreLoad: function (store) {
		var forumCheckbox = this.down('#forumCheckbox'),
			memberCheckbox = this.down('#memberCheckbox'),
			proxy = store.getProxy();

		proxy.extraParams = Ext.apply(proxy.extraParams, {
			forumArticles: forumCheckbox.getValue(),
			members: memberCheckbox.getValue()
		});

	},

	/**
	 *
	 * @param cmp checkbox
	 * @param newValue new value
	 */
	onCheckboxChange: function (cmp, newValue) {
		var me = this,
			checkboxConfig = me.getCheckboxConfig(),
			checkboxDefaultBehavior = null,
			otherCheckbox = null,
			otherCheckboxDefaultBehavior = null;

		if (cmp.itemId === 'forumCheckbox') {
			otherCheckbox = me.down('#memberCheckbox');
			if (checkboxConfig) {
				otherCheckboxDefaultBehavior = checkboxConfig.memberCheckbox;
				checkboxDefaultBehavior = checkboxConfig.forumCheckbox;
			}
		}
		else if (cmp.itemId === 'memberCheckbox') {
			otherCheckbox = me.down('#forumCheckbox');
			if (checkboxConfig) {
				otherCheckboxDefaultBehavior = checkboxConfig.forumCheckbox;
				checkboxDefaultBehavior = checkboxConfig.memberCheckbox;
			}
		}

		if (!otherCheckboxDefaultBehavior || otherCheckboxDefaultBehavior === BC.utils.BehaviorUtils.behaviors[BC.EnumMetadata.permissionLevel.constants.ENABLED.name]) {
			if (newValue) {
				otherCheckbox.setDisabled(false);
			} else {
				otherCheckbox.setDisabled(true);
			}
		}

		if (!checkboxDefaultBehavior || checkboxDefaultBehavior === BC.utils.BehaviorUtils.behaviors[BC.EnumMetadata.permissionLevel.constants.ENABLED.name]) {
			var otherValue = otherCheckbox.getValue();
			if (otherValue) {
				cmp.setDisabled(false);
			} else {
				cmp.setDisabled(true);
			}
		}

		me.onSearchParamsChanged();

	},


	onSearchParamsChanged: function () {
		var me = this,
			forumCheckbox = me.down('#forumCheckbox'),
			memberCheckbox = me.down('#memberCheckbox'),
			combo = me.down('#combo'),
			oldParams = me.getSearchParams(),
			searchParams = {
				searchValue: combo.getValue(),
				searchForumArticles: forumCheckbox.getValue(),
				searchMembers: memberCheckbox.getValue()
			};

		if (oldParams && oldParams.searchValue === searchParams.searchValue && oldParams.searchForumArticles === searchParams.searchForumArticles && oldParams.searchMembers === searchParams.searchMembers) {
			return;
		}
		me.setSearchParams(searchParams);
		me.publishState('searchParams', searchParams);
	},

	getSearchContainer: function () {

		var me = this,
			vm = me.lookupViewModel();

		return {
			xtype: 'container',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			flex: 1,
			items: [{
				xtype: 'bcPrimitiveValueCombobox',
				itemId: 'combo',
				flex: 1,
				queryParam: 'searchPattern',
				minChars: 2,
				hideTrigger: true,
				enableKeyEvents: true,
				autoSelect: false,
				queryCaching: false,
				store: {
					type: 'bcPrimitiveValueStore',
					tContext: vm.get('tContext'),
					url: 'search/findSearchPhrase.json',
					listeners: {
						beforeload: me.beforeStoreLoad.bind(me)
					}
				},
				listeners: {
					specialkey: me.onSearchComboKeyPress.bind(me),
					change: me.onSearchParamsChanged.bind(me)
				}
			}, {
				xtype: 'button',
				itemId: 'searchBtn',
				margin: '0 0 0 15',
				width: 70,
				iconCls: 'fa fa-search',
				handler: me.executeSearch.bind(me)
			}]
		}

	},

	getCheckboxContainer: function () {
		var me = this;

		return {
			xtype: 'container',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			flex: 1,
			items: [{
				xtype: 'checkbox',
				itemId: 'forumCheckbox',
				boxLabel: SDSC.i18n.text.KEY74,
				flex: 1,
				listeners: {
					change: me.onCheckboxChange.bind(me)
				}
			}, {
				xtype: 'checkbox',
				itemId: 'memberCheckbox',
				boxLabel: SDSC.i18n.text.KEY75,
				flex: 1,
				listeners: {
					change: me.onCheckboxChange.bind(me)
				}
			}]
		}

	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	initComponent: function () {

		var me = this,
			checkboxContainer = me.getCheckboxContainer(),
			searchContainer = me.getSearchContainer(),
			items = [],
			checkboxesFirst = me.checkboxesFirst;

		if (checkboxesFirst === true) {
			items.push(checkboxContainer);
			items.push(searchContainer);
		} else {
			items.push(searchContainer);
			items.push(checkboxContainer);
		}

		me.items = items;
		this.callParent(arguments);
	},

	listeners: {
		beforeSearch: function () {
			this.onSearchParamsChanged();
		}
	}

});
