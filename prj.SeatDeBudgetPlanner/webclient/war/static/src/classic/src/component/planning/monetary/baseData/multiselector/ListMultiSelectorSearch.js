/**
 * List MultiSelector Search component
 *
 * @author Vivek.gn
 * @since 13-05-2020
 */
Ext.define('SDBP.component.planning.monetary.baseData.multiselector.ListMultiSelectorSearch', {
	extend: 'BC.component.multiselector.MultiSelectorSearch',
	alias: 'widget.sdbpListMultiSelectorSearch',
	requires: [
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.field.Text',
		'Ext.layout.container.HBox',
		'Ext.util.Filter',
		'SDBP.i18n'
	],

	config: {
		/**
		 * @cfg {String} searchUrl
		 * URL to get data for multiselect component
		 */
		searchUrl: null,

		/**
		 * @cfg {Object} extraParams
		 * Defines the additional parameters required for multiselect store to get data (planningYear, volumeBasisVersion)
		 *
		 */
		extraParams: null
	},

	initComponent: function (grid) {

		this.store = Ext.create('BC.store.KeyValueStore', {
			tContext: '{tContext}',
			proxy: {
				url: this.searchUrl,
				extraParams: {
					planningYearId: null,
					dataSourceType: null
				}
			}
		});

		this.callParent(arguments);

		this.getStore().on('beforeload', function (store) {
			var me = this,
				extraParams = me.getExtraParams(),
				storeExtraParams = store.getProxy().getExtraParams();

			if (storeExtraParams.planningYearId !== extraParams.planningYear.id || storeExtraParams.dataSourceType !== extraParams.dataSourceType.id || me._forceUpdate) {
				storeExtraParams.planningYearId = extraParams.planningYear.id;
				storeExtraParams.dataSourceType = extraParams.dataSourceType.id;
			} else {
				return false;
			}
		}, this);
		this.getStore().load();
	},

	makeDockedItems: function () {
		var me = this;
		return [
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				width: '100%',
				height: 34,
				items: [
					{
						xtype: 'textfield',
						reference: 'searchField',
						dock: 'top',
						hideFieldLabel: true,
						emptyText: this.searchText,
						cls: Ext.baseCSSPrefix + 'multiselector-search-input',
						flex: 1,
						triggers: {
							clear: {
								cls: Ext.baseCSSPrefix + 'form-clear-trigger',
								handler: me.onClearSearch.bind(me),
								hidden: true
							}
						},
						listeners: {
							specialKey: me.onSpecialKey.bind(me),
							change: {
								fn: me.onSearchChange.bind(me),
								buffer: 300
							}
						}
					},
					{
						xtype: 'button',
						iconCls: 'icon-button-detailGrid-add',
						tooltip: SDBP.i18n.text.NEU,
						margin: '9 0 0 0',
						formLine: true,
						handler: me.onAddButtonClick.bind(me)
					}
				]
			}
		];
	},

	getMatchingRecords: function (records) {
		var searchGrid = this.lookupReference('searchGrid'),
			store = searchGrid.getStore(),
			selections = [],
			i, result, len;

		records = Ext.isArray(records) ? records : [records];

		for (i = 0, len = records.length; i < len; i++) {
			result = function (searchedRecord) {
				return store.queryBy(function (record) {
					return searchedRecord.get(BC.modelGen.KeyValueOTOModel.metadata.text.name) === record.get(BC.modelGen.KeyValueOTOModel.metadata.text.name);
				});
			}(records[i]);

			if (result.length === 1) {
				selections.push(result.first());
			}
		}

		return selections;
	},

	/**
	 * @param {Ext.form.field.Base} component
	 * @param {Ext.event.Event} e
	 */
	onSpecialKey: function (component, e) {
		if (e.ENTER && e.getKey() === e.ENTER) {
			return this.onAddButtonClick();
		}
	},

	onAddButtonClick: function () {
		var searchGrid = this.lookupReference('searchGrid'),
			searchField = this.lookupReference('searchField'),
			searchFieldValue = searchField.getValue(),
			searchGridStore = searchGrid.getStore(),
			newRecord = {
				text: searchFieldValue,
				id: searchFieldValue,
				externalActionDefinitionCreated: false
			},
			matchingRecord = searchGridStore.findRecord(BC.modelGen.KeyValueOTOModel.metadata.text.name, searchFieldValue, 0, false, false, true);

		if (!Ext.isEmpty(searchFieldValue)) {
			if (matchingRecord) {
				searchGrid.getSelectionModel().select(matchingRecord, true);
			} else {
				searchGridStore.insert(0, newRecord);
				searchGrid.getSelectionModel().select(searchGridStore.findRecord(BC.modelGen.KeyValueOTOModel.metadata.id.name, newRecord.id), true);
			}
		}
	},

	/**
	 * It is a copy of Ext's MultiSelectorSearch#search methods and it adds "anyMatch" into the filter
	 * @override  of  @link {Ext.view.MultiSelectorSearch#search}
	 * @param text
	 *
	 */
	search: function (text) {
		var me = this,
			filter = me.searchFilter,
			filters = me.getSearchStore().getFilters();

		if (text) {
			filters.beginUpdate();

			if (filter) {
				filter.setValue(text);
			} else {
				me.searchFilter = filter = new Ext.util.Filter({
					id: 'search',
					anyMatch: true,
					property: me.field,
					value: text
				});
			}

			filters.add(filter);

			filters.endUpdate();
		} else if (filter) {
			filters.remove(filter);
		}
	},

	hideDockedItemsOnFocus: function() {
		return;
	}
});
