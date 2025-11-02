Ext.define('Ext.locale.de_DE.data.validator.Bound', {
	override: 'Ext.data.validator.Bound',

	config: {
		emptyMessage: 'Muss anwesend sein',
		minOnlyMessage: 'Wert muss größer als {0} sein',
		maxOnlyMessage: 'Wert muss kleiner als {0} sein',
		bothMessage: 'Der Wert muss zwischen {0} und {1} liegen.'
	}
});