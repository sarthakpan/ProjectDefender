import { Pipe, PipeTransform } from "@angular/core";

@Pipe({ name: "searchFilter" })

export class SearchFilterPipe implements PipeTransform {
    transform(value: any, args?: any): any {
        if (!value) return null;
        if (!args) return value;
        args = args.toLowerCase();
        debugger;
        return value.filter(function (item: any) {
            return JSON.stringify(item).toLowerCase().includes(args);
        });
    }
}

@Pipe({ name: 'filter' })
export class FilterPipe implements PipeTransform {
    transform(items?: Array<any>, key?: string, value?: string, returnColumn?: string): Array<any> {
        // console.log(items, key, value, returnColumn);
        if (!items) return [];
        if (!value || new RegExp('null').test(value)) return [];
        if (!value || new RegExp('__').test(value)) return [];
        if (!returnColumn) return [];
        if (!key) return [];
        const matchedObj = items.find(each => each[key] === value)
        if (!matchedObj) return [];
        
        // console.log(matchedObj, items,key,value,returnColumn);

        return matchedObj[returnColumn];
    }
}
