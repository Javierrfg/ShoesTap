package com.example.shoestap.model

object ShoeProvider {
    fun returnShoeList(): List<Item> {
        val shoeList = mutableListOf<Item>()

        shoeList.add(Item("Zapatillas Deportivas", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500", 99.99))
        shoeList.add(Item("Zapatos Formales", "https://hushpuppiescl.vtexassets.com/arquivos/ids/442703/HP110011463_111_1.jpg?v=638887982529930000", 79.99))
        shoeList.add(Item("Botas de Cuero", "https://images.unsplash.com/photo-1608256246200-53e635b5b65f?w=500", 149.99))
        shoeList.add(Item("Zapatillas Urbanas", "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=500", 129.99))
        shoeList.add(Item("Sandalias de Verano", "https://images.unsplash.com/photo-1603487742131-4160ec999306?w=500", 49.99))
        shoeList.add(Item("Zapatos Casuales", "https://media.falabella.com/falabellaCL/15823014_1/w=1500,h=1500,fit=cover", 89.99))
        shoeList.add(Item("Zapatillas de Running", "https://conterspe.vtexassets.com/arquivos/ids/191278-800-auto?v=638483065567970000&width=800&height=auto&aspect=true", 199.99))
        shoeList.add(Item("Mocasínes", "https://images.unsplash.com/photo-1533867617858-e7b97e060509?w=500", 169.99))
        shoeList.add(Item("Botas de Nieve", "https://i5.walmartimages.com/asr/97f7b2d3-6cc8-4e2a-84c9-5e3b47b743d5.8560ebabb165e85631279a35f3067cee.jpeg?odnHeight=612&odnWidth=612&odnBg", 119.99))
        shoeList.add(Item("Zapatillas de Lona", "https://cl-cenco-pim-resizer.ecomm.cencosud.com/unsafe/adaptive-fit-in/3840x0/filters:quality(75)/prd-cl/product-medias/df83b0b8-1ed2-4594-8230-312e963c8c18/MK1NFTJFI3/MK1NFTJFI3-1/1709067127579-MK1NFTJFI3-1-1.jpg", 59.99))

        return shoeList
    }
}