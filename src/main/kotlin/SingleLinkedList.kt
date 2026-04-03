package org.example

class SingleLinkedList : CustomList {

    // Внутренний класс для узла
    private class Node(var value: Int, var next: Node? = null)

    private var head: Node? = null   // первый узел
    private var tail: Node? = null   // последний узел (для быстрого добавления)
    override var size: Int = 0
        private set

    // Добавление в конец
    override fun add(element: Int) {
        val newNode = Node(element)
        if (head == null) {
            head = newNode
            tail = newNode
        } else {
            tail?.next = newNode
            tail = newNode
        }
        size++
    }
    // Замена элемента по индексу
    override operator fun set(index: Int, value: Int) {
        if (index < 0 || index >= size) {
            throw IndexOutOfBoundsException("Index: $index, Size: $size")
        }
        var current = head
        var i = 0
        while (current != null) {
            if (i == index) {
                current.value = value
                return
            }
            current = current.next
            i++
        }
    }
    // Добавление в начало
    override fun addFirst(element: Int) {
        val newNode = Node(element)
        newNode.next = head
        head = newNode
        if (tail == null) {
            tail = head
        }
        size++
    }

    // Получение элемента по индексу
    override operator fun get(index: Int): Int {
        if (index < 0 || index >= size) {
            throw IndexOutOfBoundsException("Index: $index, Size: $size")
        }
        var current = head
        var i = 0
        while (current != null) {
            if (i == index) {
                return current.value
            }
            current = current.next
            i++
        }
        throw IndexOutOfBoundsException()
    }



    // Поиск индекса элемента
    override fun indexOf(element: Int): Int {
        var current = head
        var i = 0
        while (current != null) {
            if (current.value == element) {
                return i
            }
            current = current.next
            i++
        }
        return -1
    }

    // Удаление первого вхождения элемента
    override fun remove(element: Int): Boolean {
        if (head == null) return false

        // Если удаляем голову
        if (head?.value == element) {
            head = head?.next
            if (head == null) {
                tail = null
            }
            size--
            return true
        }

        var prev = head
        var current = head?.next
        while (current != null) {
            if (current.value == element) {
                prev?.next = current.next
                if (current.next == null) {
                    tail = prev
                }
                size--
                return true
            }
            prev = current
            current = current.next
        }
        return false
    }

    // Итератор
    override fun iterator(): Iterator<Int> {
        return object : Iterator<Int> {
            private var current = head

            override fun hasNext(): Boolean {
                return current != null
            }

            override fun next(): Int {
                if (current == null) throw NoSuchElementException()
                val value = current!!.value
                current = current!!.next
                return value
            }
        }
    }

    // Функция для удобного создания списка из нескольких элементов
    companion object {
        fun singleLinkedListOf(vararg items: Int): SingleLinkedList {
            val list = SingleLinkedList()
            for (item in items) {
                list.add(item)
            }
            return list
        }
    }
}