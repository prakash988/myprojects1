/**
 * Check, if extraParams changed since last load
 *
 * @author jaroslav.rulisek
 * @since 27.04.2021
 */
Ext.define('SDBP.view.planning.monetary.budget.analysis.detail.checkParamsKeyValueStore', {
	extend: 'BC.store.KeyValueStore',
	alias: 'store.checkParamsKeyValueStore',

	listeners: {
		beforeload: function () {
			return this.onBeforeLoadFce.apply(this, arguments);
		}
	},

	onBeforeLoadFce: function (store) {
		const extraParams = JSON.stringify(store.getProxy().getExtraParams());

		if (store.lastExtraParams !== extraParams) {
			store.lastExtraParams = extraParams;
			return true;
		}

		return false;
	}
});