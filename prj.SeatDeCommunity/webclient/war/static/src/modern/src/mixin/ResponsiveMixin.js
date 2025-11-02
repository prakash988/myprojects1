/**
 * TODO - add description
 *
 * @author vladi
 * @since 7. 6. 2019
 */
Ext.define('SDSC.mixin.ResponsiveMixin', {
	extend: 'Ext.mixin.Responsive',

	privates: {
		applyResponsiveFormulas: function (formulas) {

			var minLayoutType = null;
			var minimalLayoutTypeCode = BC.minimalLayoutTypeCode;
			var types = SDSC.EnumMetadata.view.LayoutType.constants;
			var newResponsiveFormulas = {};
			if (minimalLayoutTypeCode) {
				if (Ext.isObject(types)) {
					for (var item in types) {
						if (types[item].layoutCode === minimalLayoutTypeCode) {
							minLayoutType = types[item];
							break;
						}
					}
				}
			}

			if (minLayoutType) {
				var layoutName = minLayoutType.name.toLowerCase();
				if (Ext.isObject(formulas)) {
					for (var prop in formulas) {
						var type = SDSC.EnumMetadata.view.LayoutType.constants[prop.toUpperCase()];
						if (type && type.layoutType >= minLayoutType.layoutType) {
							if (prop === 'extra_small') {
								newResponsiveFormulas[prop] = 'width < 576';
							} else if (prop === 'small') {
								newResponsiveFormulas[prop] = ((prop === layoutName) ? 'width > 0' : 'width >= 576') + ' && width < 768';
							} else if (prop === 'medium') {
								newResponsiveFormulas[prop] = ((prop === layoutName) ? 'width > 0' : 'width >= 768') + ' && width < 992';
							} else if (prop === 'large') {
								newResponsiveFormulas[prop] = ((prop === layoutName) ? 'width > 0' : 'width >= 992') + ' && width < 1200';
							} else if (prop === 'extra_large') {
								newResponsiveFormulas[prop] = ((prop === layoutName) ? 'width > 0' : 'width >= 1200');
							}
						} else {
							newResponsiveFormulas[prop] = 'width == 0';
						}
					}
					formulas = newResponsiveFormulas;
				}
			}

			//This part of the code is copied from the mixin [Ext.mixin.Responsive] - [applyResponsiveFormulas]
			//It is useful to analyze how the extend/override of mixins works
			var fn, name, ret;

			if (formulas) {
				ret = {};

				for (name in formulas) {
					if (Ext.isString(fn = formulas[name])) {
						fn = Ext.createRuleFn(fn);
					}

					ret[name] = fn;
				}
			}
			return ret;
		}
	}
});