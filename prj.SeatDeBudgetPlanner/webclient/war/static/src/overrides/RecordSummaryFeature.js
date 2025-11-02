/**
 * HPTASK PDA 21.10.2021 Remove this override when the project's dependencies will have been updated to lib.Sencha.bc.common 7.2.7
 *
 * @author petr.darbujan
 * @since 11.04.2023
 */
Ext.define('SDBP.overrides.RecordSummaryFeature', {
	override: 'BC.component.grid.feature.RecordSummaryFeature',

	/**
	 * @override
	 */
	getSummary: function (store, type, field, group) {

		if (type === 'record') {
			//return (store.getSummaryRecord()) ? store.getSummaryRecord().get(field) : '';
			return (this.summaryRecord) ? this.summaryRecord.get(field) : '';
		} else {
			if (type) {
				throw 'Invalid summaryType: "' + type + '"  - ' + this.getClassName() + ' allows only the "record" summaryType.'
			}
		}
	},

	/**
	 * @override
	 */
	onReaderRawData: function (data) {
		this.callParent([arguments]);

		if (this.grid.store && this.grid.store.proxy.reader.getSummaryRootProperty() && Ext.isObject(this.summaryRecord)) {

			const getValue = (path, obj) => path.split('.').reduce((acc, c) => acc && acc[c], obj);

			const summaryData = getValue(this.grid.store.proxy.reader.getSummaryRootProperty(), data);
			if (summaryData) {
				this.summaryRecord.set(summaryData);
			}
		}
	},
});